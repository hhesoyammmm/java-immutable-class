package ru.aston.hometask.builder;

import java.util.Objects;

public class Computer {

    private final String processor;
    private final int memoryGb;
    private final int storageGb;

    private Computer(Builder builder) {
        this.processor = builder.processor;
        this.memoryGb = builder.memoryGb;
        this.storageGb = builder.storageGb;
    }

    public static class Builder {

        private String processor;
        private int memoryGb;
        private int storageGb;

        public Builder processor(String processor) {
            this.processor = Objects.requireNonNull(processor, "Процессор не должен быть null");
            return this;
        }

        public Builder memoryGb(int memoryGb) {
            if (memoryGb <= 0) {
                throw new IllegalArgumentException("Объём памяти должен быть положительным");
            }
            this.memoryGb = memoryGb;
            return this;
        }

        public Builder storageGb(int storageGb) {
            if (storageGb <= 0) {
                throw new IllegalArgumentException("Объём накопителя должен быть положительным");
            }
            this.storageGb = storageGb;
            return this;
        }

        public Computer build() {
            if (processor == null || processor.isBlank()) {
                throw new IllegalStateException("Необходимо указать процессор");
            }
            if (memoryGb == 0 || storageGb == 0) {
                throw new IllegalStateException("Необходимо указать память и накопитель");
            }
            return new Computer(this);
        }
    }

    @Override
    public String toString() {
        return "Компьютер: процессор=" + processor
                + ", оперативная память=" + memoryGb + " ГБ"
                + ", накопитель=" + storageGb + " ГБ";
    }
}
