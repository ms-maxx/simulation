package com.Simulation;

import com.Simulation.entitis.Coordinates;
import com.Simulation.entitis.Entity;
import com.Simulation.entitis.creatures.Creature;
import com.Simulation.mapjungle.MapJungle;

import java.util.*;

public class BfsPathFinder {

    public List<Coordinates> findPathToTarget(MapJungle mapJungle, Coordinates coordinates){
        Set<Coordinates> visitedCells = new HashSet<>();
        Deque<Coordinates> processingCells = new ArrayDeque<>();
        Map<Coordinates, Coordinates> cameFrom = new HashMap<>();

        Coordinates target = null;

        Creature currentCreature = (Creature) mapJungle.getEntity(coordinates);

        visitedCells.add(coordinates);
        processingCells.offerLast(coordinates);

        while(!processingCells.isEmpty()){
            Coordinates currentCell = processingCells.pollFirst();

            if(canEatTarget(mapJungle, currentCell, currentCreature)){
                target = currentCell;
                break;
            }

            for(Coordinates neighborCell : getNeighborCell(currentCell)){
                if(!visitedCells.contains(neighborCell)){
                    if(canEatTarget(mapJungle, neighborCell, currentCreature)
                            || mapJungle.isSquareEmpty(neighborCell)) {
                        visitedCells.add(neighborCell);
                        processingCells.offerLast(neighborCell);
                        cameFrom.put(neighborCell, currentCell);
                    }
                }
            }

        }

        List<Coordinates> path = new ArrayList<>();

        if(target == null){
            return path;
        }

        Coordinates pathCoordinates = target;

        while(pathCoordinates != null){
            path.add(pathCoordinates);
            pathCoordinates = cameFrom.get(pathCoordinates);
        }

        Collections.reverse(path);

        path.remove(0);

        return path;
    }

    private boolean canEatTarget(MapJungle mapJungle, Coordinates targetCoordinates,
                                 Creature currentCreature){
        if(!mapJungle.isSquareEmpty(targetCoordinates)){
            Entity target = mapJungle.getEntity(targetCoordinates);
            return currentCreature.CanEat(target);
        }

       return false;
    }

    private Set<Coordinates> getNeighborCell(Coordinates coordinates){
        Set<Coordinates> neighborCoordinates = new HashSet<>();

        int x = coordinates.getWidth();
        int y = coordinates.getHeight();

        Coordinates[] adjacentCells = {
                new Coordinates(x + 1, y),
                new Coordinates(x - 1, y),
                new Coordinates(x, y + 1),
                new Coordinates(x, y - 1)
        };

        for (Coordinates neighborCell : adjacentCells){
            if(neighborCell.getHeight() > 0 && neighborCell.getHeight() <= MapJungle.HEIGHT_SIZE
            && neighborCell.getWidth() > 0 && neighborCell.getWidth() <= MapJungle.WEIGHT_SIZE){
                neighborCoordinates.add(neighborCell);
            }
        }

        return neighborCoordinates;
    }

    public Coordinates getNextCoordinates(List<Coordinates> path){
        return path.remove(0);
    }
}