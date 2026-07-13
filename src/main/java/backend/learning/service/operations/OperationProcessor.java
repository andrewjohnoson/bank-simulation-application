package backend.learning.service.operations;

public interface OperationProcessor {
    void process();
    OperationType getOperationType();
}
