package com.julia.backend.entry;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Entry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EntryType type;

    @Column(nullable = false)
    private LocalDateTime startTime;

    private LocalDateTime endTime;      // 只有 SLEEP 用

    private Integer amountMl;           // 只有 FEEDING 用

    @Enumerated(EnumType.STRING)
    private DiaperType diaperType;      // 只有 DIAPER 用

    @Column(length = 500)
    private String note;

    protected Entry() {
        // JPA 需要一个无参构造函数
    }

    public Entry(EntryType type, LocalDateTime startTime) {
        this.type = type;
        this.startTime = startTime;
    }

    public Long getId() { return id; }

    public EntryType getType() { return type; }
    public void setType(EntryType type) { this.type = type; }

    public LocalDateTime getStartTime() { return startTime; }
    public void setStartTime(LocalDateTime startTime) { this.startTime = startTime; }

    public LocalDateTime getEndTime() { return endTime; }
    public void setEndTime(LocalDateTime endTime) { this.endTime = endTime; }

    public Integer getAmountMl() { return amountMl; }
    public void setAmountMl(Integer amountMl) { this.amountMl = amountMl; }

    public DiaperType getDiaperType() { return diaperType; }
    public void setDiaperType(DiaperType diaperType) { this.diaperType = diaperType; }

    public String getNote() { return note; }
    public void setNote(String note) { this.note = note; }
}