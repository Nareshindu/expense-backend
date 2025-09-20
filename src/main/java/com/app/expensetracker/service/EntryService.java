package com.app.expensetracker.service;

import com.app.expensetracker.model.Entry;
import com.app.expensetracker.repository.EntryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EntryService {

    private final EntryRepository entryRepository;

    public EntryService(EntryRepository entryRepository) {
        this.entryRepository = entryRepository;
    }

    public Entry saveEntry(Entry entry) {
        return entryRepository.save(entry);
    }

    public List<Entry> getAllEntries() {
        return entryRepository.findAll();
    }

    public void deleteEntry(Long id) {
        entryRepository.deleteById(id);
    }

    public double getIncome() {
        return entryRepository.findAll().stream()
                .filter(e -> e.getType().equalsIgnoreCase("INCOME"))
                .mapToDouble(Entry::getAmount)
                .sum();
    }

    public double getExpense() {
        return entryRepository.findAll().stream()
                .filter(e -> e.getType().equalsIgnoreCase("EXPENSE"))
                .mapToDouble(Entry::getAmount)
                .sum();
    }

    public double getBalance() {
        return getIncome() - getExpense();
    }
}
