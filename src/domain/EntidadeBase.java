package domain;

import java.time.LocalDateTime;

public abstract class EntidadeBase {
    protected final String id;
    protected final LocalDateTime criadoEm;

    protected EntidadeBase(String id, LocalDateTime criadoEm) {
        this.id = id;
        this.criadoEm = criadoEm;
    }

    public String getId() { return id; }
    public LocalDateTime getCriadoEm() { return criadoEm; }
}
