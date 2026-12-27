package com.mycompany.ludo_game;


import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Algo {

     final int MAX_DEPTH = 3;

    public Map<String, String> getBestMove(int diceResult, StateClass state, List<String> availableMoves) {
        String bestMove = null;
        int bestEval = Integer.MIN_VALUE;

        for (String move : availableMoves) {
            StateClass newState = state.makeMove(move, diceResult);
            int eval = expectiminimax(newState, 1, true, diceResult, Integer.MIN_VALUE, Integer.MAX_VALUE);

            if (eval > bestEval) {
                bestEval = eval;
                bestMove = move;
            }
        }

        Map<String, String> map = new HashMap<>();
        map.put("move", bestMove);
        map.put("eval", Integer.toString(bestEval));
        return map;
    }

    public int expectiminimax(StateClass initialState, int depth, boolean isMaxPlayer, int diceResult, int alpha, int beta) {
        if (depth == MAX_DEPTH || initialState.isOverGame()) {
            return initialState.evaluation();
        }

        if (isMaxPlayer) {
            int maxEval = Integer.MIN_VALUE;
            for (StateClass state : initialState.getNextStates(diceResult)) {
                int eval = expectiChance(state, depth + 1, false, alpha, beta);
                maxEval = Math.max(maxEval, eval);
                alpha = Math.max(alpha, eval);
                if (beta <= alpha) {
                    break;
                }
            }
            return maxEval;
        } else {
            int minEval = Integer.MAX_VALUE;
            for (StateClass state : initialState.getNextStates(diceResult)) {
                int eval = expectiChance(state, depth + 1, true, alpha, beta);
                minEval = Math.min(minEval, eval);
                beta = Math.min(beta, eval);
                if (beta <= alpha) {
                    break;
                }
            }
            return minEval;
        }
    }

    private int expectiChance(StateClass initState, int depth, boolean isMaxPlayer, int alpha, int beta) {
        double expectedValue = 0.0;

        for (int roll = 1; roll <= 6; roll++) {
            for (StateClass state : initState.getNextStates(roll)) {
                int eval = expectiminimax(state, depth, isMaxPlayer, roll, alpha, beta);
                expectedValue += eval / 6.0;
                if (isMaxPlayer) {
                    alpha = Math.max(alpha, eval);
                } else {
                    beta = Math.min(beta, eval);
                }
                if (beta <= alpha) {
                    break;
                }
            }
        }
        return (int) expectedValue;
    }
}



//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//
//public class Algo {
//
//    public Map<String, String> getBestMove(int diceResult, StateClass state,List<String> availableMoves) {
//
//        String bestMove = null;
//        int bestEval = Integer.MIN_VALUE;
//
//        for (String move : availableMoves) {
//            StateClass newState = state.makeMove(move, diceResult);
//            int eval = expectiminimax(newState, 3, true, diceResult);
//
//            if (eval > bestEval) {
//                bestEval = eval;
//                bestMove = move;
//            }
//        }
//        Map<String, String> map = new HashMap<>();
//        map.put("move", bestMove);
//        map.put("eval", Integer.toString(bestEval));
//        return map;
//    }
//
//    int MAX_DEPTH = 3;
//
//    public int expectiminimax(StateClass initialState, int depth, boolean isMaxPlayer, int diceResult) {
//        if (depth == MAX_DEPTH || initialState.isOverGame()) {
//            return initialState.evaluation();
//        }
//
//        if (isMaxPlayer) {
//            int maxEval = Integer.MIN_VALUE;
//            for (StateClass state : initialState.getNextStates(diceResult)) {
//                int eval = expectiChance(state, depth + 1, false);
//                maxEval = Math.max(maxEval, eval);
//            }
//            return maxEval;
//        } else {
//            int minEval = Integer.MAX_VALUE;
//            for (StateClass state : initialState.getNextStates(diceResult)) {
//                int eval = expectiChance(state, depth + 1, true);
//                minEval = Math.min(minEval, eval);
//            }
//            return minEval;
//        }
//    }
//
//    private int expectiChance(StateClass initState, int depth, boolean isMaxPlayer) {
//        double expectedValue = 0.0;
//        Dice dice = new Dice();
//        int roll = dice.roll();
//        for (StateClass state : initState.getNextStates(roll)) {
//            int eval = expectiminimax(state, depth + 1, isMaxPlayer, roll);
//            expectedValue += eval * 1.0 / 6;
//        }
//
//        return (int) expectedValue;
//    }
//
//}
//
