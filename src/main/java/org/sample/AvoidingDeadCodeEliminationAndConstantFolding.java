package org.sample;

import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.State;
import org.openjdk.jmh.infra.Blackhole;

@State(Scope.Benchmark)
public class AvoidingDeadCodeEliminationAndConstantFolding {

//    В JMH есть специальный класс, который принимает различные значения и помогает
//    избежать удаления мертвого кода

//    Приведенный код разделяет две строки по отдельности и обрабатывает их по одной —
//    возвращать ничего не нужно. Выбирайте этот подход, если у вас есть два или более
//    результатов, и вы не можете вернуть их по отдельности.
    @Benchmark
    public void testMethod(Blackhole blackhole) {
        blackhole.consume("Hello".toUpperCase());
        blackhole.consume("World".toUpperCase());
    }

//    В приведенном выше примере есть две жестко закодированные строки, что означает, что JVM
//    может выполнить оптимизации и пропустить необходимую операцию. Это обычный случай
//    свертывания констант. Чтобы избежать подобной ситуации, давайте передадим эти строки из
//    объекта состояния:
    @State(Scope.Benchmark)
    public static class BenchmarkState {
        public String str1 = "Hello";
        public String str2 = "World";
    }

    @Benchmark
    public void testMethod1(BenchmarkState state, Blackhole blackhole) {
        blackhole.consume(state.str1.toUpperCase());
        blackhole.consume(state.str2.toUpperCase());
    }

//    Теперь обе переменные объявлены вне бенчмарка, что предотвращает получение нежелательных
//    результатов.
}
