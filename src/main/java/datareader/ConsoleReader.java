package datareader;

@FunctionalInterface
public interface ConsoleReader<B> {
    //todo валидация внутри метода во всех наследниках
    void readData(B builder);
}