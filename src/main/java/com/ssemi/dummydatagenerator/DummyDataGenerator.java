package com.ssemi.dummydatagenerator;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.ssemi.dummydatagenerator.model.Order;
import com.ssemi.dummydatagenerator.model.OrderStatus;
import com.ssemi.dummydatagenerator.model.Sample;

import java.io.*;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class DummyDataGenerator {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
    private static final Type SAMPLE_LIST_TYPE = new TypeToken<List<Sample>>() {}.getType();
    private static final Type ORDER_LIST_TYPE = new TypeToken<List<Order>>() {}.getType();

    private final String dataDir;

    private static final String[][] SAMPLE_DATA = {
        {"S-001", "실리콘 웨이퍼-8인치",    "0.5", "0.92", "480"},
        {"S-002", "GaN 에피택셜-4인치",     "0.3", "0.78", "220"},
        {"S-003", "SiC 파워기판-6인치",     "0.8", "0.92",  "30"},
        {"S-004", "포토레지스트-PR7",        "0.2", "0.95", "910"},
        {"S-005", "산화막 웨이퍼-SiO2",     "0.6", "0.88",   "0"},
        {"S-006", "AlGaN HEMT 기판",        "1.2", "0.75",  "60"},
        {"S-007", "InP 에피택셜-3인치",     "1.5", "0.70",  "15"},
        {"S-008", "다이아몬드 기판",         "2.0", "0.65",   "5"},
    };

    private static final String[] CUSTOMERS = {
        "LG이노텍", "삼성전자 파운드리", "SK하이닉스", "DB하이텍",
        "한국전자기술연구원", "연세대 반도체연구소", "POSTECH 나노연구실", "한화시스템"
    };

    private static final OrderStatus[] STATUSES = {
        OrderStatus.RESERVED, OrderStatus.PRODUCING,
        OrderStatus.CONFIRMED, OrderStatus.RELEASED, OrderStatus.REJECTED
    };

    public DummyDataGenerator(String dataDir) {
        this.dataDir = dataDir;
    }

    public void generate(boolean overwrite) throws IOException {
        Files.createDirectories(Paths.get(dataDir));
        generateSamples(overwrite);
        generateOrders(overwrite);
    }

    private void generateSamples(boolean overwrite) throws IOException {
        Path path = Paths.get(dataDir, "samples.json");
        List<Sample> existing = loadJson(path, SAMPLE_LIST_TYPE);

        if (!overwrite && !existing.isEmpty()) {
            System.out.printf("  [SKIP] samples.json 이미 존재 (%d건). --overwrite 옵션 사용 시 덮어쓰기.%n", existing.size());
            return;
        }

        List<Sample> samples = new ArrayList<>();
        for (String[] row : SAMPLE_DATA) {
            samples.add(new Sample(
                    row[0], row[1],
                    Double.parseDouble(row[2]),
                    Double.parseDouble(row[3]),
                    Integer.parseInt(row[4])
            ));
        }

        saveJson(path, samples);
        System.out.printf("  [완료] samples.json 생성 (%d건)%n", samples.size());
        for (Sample s : samples) {
            System.out.println("         " + s.getSampleId() + " - " + s.getName());
        }
    }

    private void generateOrders(boolean overwrite) throws IOException {
        Path path = Paths.get(dataDir, "orders.json");
        List<Order> existing = loadJson(path, ORDER_LIST_TYPE);

        if (!overwrite && !existing.isEmpty()) {
            System.out.printf("  [SKIP] orders.json 이미 존재 (%d건). --overwrite 옵션 사용 시 덮어쓰기.%n", existing.size());
            return;
        }

        List<Order> orders = new ArrayList<>();
        Random rnd = new Random(42);
        String[] sampleIds = Arrays.stream(SAMPLE_DATA).map(r -> r[0]).toArray(String[]::new);

        for (int i = 1; i <= 20; i++) {
            String orderId = String.format("ORD-20260612-%04d", i);
            String sampleId = sampleIds[rnd.nextInt(sampleIds.length)];
            String customer = CUSTOMERS[rnd.nextInt(CUSTOMERS.length)];
            int quantity = (rnd.nextInt(10) + 1) * 50;
            OrderStatus status = STATUSES[rnd.nextInt(STATUSES.length)];
            String createdAt = LocalDateTime.now()
                    .minusDays(rnd.nextInt(30))
                    .format(FORMATTER);

            orders.add(new Order(orderId, sampleId, customer, quantity, status, createdAt));
        }

        saveJson(path, orders);
        System.out.printf("  [완료] orders.json 생성 (%d건)%n", orders.size());
        for (Order o : orders) {
            System.out.println("         " + o.getOrderId());
        }
    }

    @SuppressWarnings("unchecked")
    private <T> List<T> loadJson(Path path, Type type) {
        if (!Files.exists(path)) return new ArrayList<>();
        try (FileReader reader = new FileReader(path.toFile(), StandardCharsets.UTF_8)) {
            List<T> list = GSON.fromJson(reader, type);
            return list != null ? list : new ArrayList<>();
        } catch (IOException e) {
            return new ArrayList<>();
        }
    }

    private void saveJson(Path path, Object data) throws IOException {
        try (Writer writer = new FileWriter(path.toFile(), StandardCharsets.UTF_8)) {
            GSON.toJson(data, writer);
        }
    }
}
