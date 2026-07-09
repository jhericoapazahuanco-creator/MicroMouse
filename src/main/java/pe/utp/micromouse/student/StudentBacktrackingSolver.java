package pe.utp.micromouse.student;

import pe.utp.micromouse.solver.MoveDecision;
import pe.utp.micromouse.solver.MoveResult;
import pe.utp.micromouse.solver.MouseSolver;
import pe.utp.micromouse.solver.SolverContext;

/**
 * STUB 3. Backtracking explícito.
 * Use una pila para recordar la ruta. Cuando no haya movimientos no visitados,
 * devuelva MoveDecision.backtrack(direccionInversa, "retroceso").
 */
public class StudentBacktrackingSolver implements MouseSolver {
    @Override public String getName() { return "STUB: Backtracking del estudiante"; }
    @Override public void reset() { /* TODO: pilas, visitados, dirección previa. */ }

    @Override
    public MoveDecision nextMove(SolverContext context) {
        // TODO:
        // - elegir una opción no visitada;
        // - guardar la decisión;
        // - si no hay opciones, volver a la posición anterior.
        return MoveDecision.stop("TODO: implemente StudentBacktrackingSolver.nextMove().");
    }

    @Override public void onMoveResult(MoveResult result) { /* TODO opcional */ }
}
