import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class DiasSemana {

    private static final List<String> DIAS = List.of(
        "Lunes",
        "Martes",
        "Miercoles",
        "Jueves",
        "Viernes",
        "Sabado",
        "Domingo"
    );

    public Map<Integer, String> calcularDiasSemana() {
        return IntStream
        .rangeClosed(1, DIAS.size())
            .boxed()
            .collect(Collectors.toMap(
                numero -> numero,
                numero -> DIAS.get(numero - 1),
                (valorActual, nuevoValor) -> valorActual,
                LinkedHashMap::new
            ));
    }
}