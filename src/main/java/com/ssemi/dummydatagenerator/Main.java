package com.ssemi.dummydatagenerator;

import java.io.IOException;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;

/**
 * DummyDataGenerator PoC - 테스트용 Dummy 데이터 생성 Tool
 *
 * 시료(Sample) 8종 + 주문(Order) 20건을 JSON 파일로 생성합니다.
 * 생성된 데이터는 DataPersistence / DataMonitor 와 공유됩니다.
 *
 * 사용법:
 *   기본 실행        : java -jar DummyDataGenerator.jar
 *   경로 지정        : java -Ddata.path=./data -jar DummyDataGenerator.jar
 *   기존 데이터 덮어쓰기 : java -jar DummyDataGenerator.jar --overwrite
 */
public class Main {
    public static void main(String[] args) throws IOException {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        System.setErr(new PrintStream(System.err, true, StandardCharsets.UTF_8));
        String dataDir = System.getProperty("data.path", "data");
        List<String> argList = Arrays.asList(args);
        boolean overwrite = argList.contains("--overwrite");

        System.out.println("================================================================");
        System.out.println("  DummyDataGenerator PoC - 테스트 데이터 생성 Tool");
        System.out.println("================================================================");
        System.out.println("  데이터 경로 : " + dataDir);
        System.out.println("  덮어쓰기    : " + (overwrite ? "YES" : "NO (기존 데이터 유지)"));
        System.out.println("----------------------------------------------------------------");

        DummyDataGenerator generator = new DummyDataGenerator(dataDir);
        generator.generate(overwrite);

        System.out.println("----------------------------------------------------------------");
        System.out.println("  생성 완료. DataMonitor 를 실행하여 데이터를 확인하세요.");
        System.out.println("================================================================");
    }
}
