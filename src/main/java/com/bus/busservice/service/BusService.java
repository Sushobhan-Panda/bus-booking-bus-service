package com.bus.busservice.service;

import com.bus.busservice.dto.BusRequest;
import com.bus.busservice.dto.BusResponse;
import com.bus.busservice.exception.BusinessException;
import com.bus.busservice.model.Bus;
import com.bus.busservice.model.BusStop;
import com.bus.busservice.repository.BusRepository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class BusService {

    private static final Logger log =
            LoggerFactory.getLogger(BusService.class);

    private final BusRepository repository;

    public BusService(BusRepository repository) {
        this.repository = repository;
    }

    // ---------------- CREATE ----------------
    public Bus createBus(BusRequest request) {

        log.info("Creating bus route {}", request.getRouteCode());

        validateBusRequest(request);

        List<BusStop> stops = new ArrayList<>();

        for (var s : request.getStops()) {
            stops.add(new BusStop(
                    s.getStopName(),
                    s.getOrder(),
                    s.getArrivalTime(),
                    s.getDepartureTime()
            ));
        }

        stops.sort(Comparator.comparingInt(BusStop::getOrder));

        Bus bus = new Bus();
        bus.setBusNumber(request.getBusNumber());
        bus.setOperatorName(request.getOperatorName());
        bus.setRouteCode(request.getRouteCode());
        bus.setDirection(request.getDirection());
        bus.setStartPoint(request.getStartPoint());
        bus.setEndPoint(request.getEndPoint());
        bus.setType(request.getType());
        bus.setCapacity(request.getCapacity());
        bus.setFare(request.getFare());
        bus.setStops(stops);

        return repository.save(bus);
    }

    // ---------------- VALIDATION ----------------
    private void validateBusRequest(BusRequest req) {

        if (req.getDirection() == null ||
                !(req.getDirection().equalsIgnoreCase("UP")
                        || req.getDirection().equalsIgnoreCase("DOWN"))) {
            throw new BusinessException("Direction must be UP or DOWN");
        }

        if (req.getStops() == null || req.getStops().size() < 2) {
            throw new BusinessException("At least two stops are required");
        }

        if (!req.getStops().get(0).getStopName()
                .equalsIgnoreCase(req.getStartPoint())) {
            throw new BusinessException("First stop must be startPoint");
        }

        if (!req.getStops().get(req.getStops().size() - 1).getStopName()
                .equalsIgnoreCase(req.getEndPoint())) {
            throw new BusinessException("Last stop must be endPoint");
        }
    }

    public List<Bus> getAll() {
        log.info("Fetching all buses");
        return repository.findAll();
    }

    // ---------------- SEARCH ----------------
    public List<BusResponse> search(String source, String destination) {

        List<BusResponse> result = new ArrayList<>();

        for (Bus bus : repository.findAll()) {

            BusStop sourceStop = null;
            BusStop destStop = null;

            for (BusStop stop : bus.getStops()) {
                if (stop.getStopName().equalsIgnoreCase(source)) {
                    sourceStop = stop;
                }
                if (stop.getStopName().equalsIgnoreCase(destination)) {
                    destStop = stop;
                }
            }

            if (sourceStop != null && destStop != null &&
                    sourceStop.getOrder() < destStop.getOrder()) {

                BusResponse r = new BusResponse();
                r.setBusId(bus.getId());
                r.setBusNumber(bus.getBusNumber());
                r.setOperatorName(bus.getOperatorName());
                r.setSource(source);
                r.setDestination(destination);
                r.setBoardingTime(sourceStop.getDepartureTime());
                r.setArrivalTime(destStop.getArrivalTime());
                r.setFare(bus.getFare());

                result.add(r);
            }
        }

        return result;
    }

    // ---------------- DELETE ----------------
    public void deleteBus(String busId) {
        if (!repository.existsById(busId)) {
            throw new BusinessException("Bus not found with id " + busId);
        }
        repository.deleteById(busId);
        log.info("Bus deleted with id {}", busId);
    }
}
