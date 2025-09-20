package com.app.expensetracker.controller;

import com.app.expensetracker.model.Entry;
import com.app.expensetracker.service.EntryService;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/entries")
public class EntryController {

    private final EntryService entryService;

    public EntryController(EntryService entryService) {
        this.entryService = entryService;
    }

    @PostMapping
    public Entry addEntry(@RequestBody Entry entry) {
        return entryService.saveEntry(entry);
    }

    @GetMapping
    public List<Entry> getEntries() {
        return entryService.getAllEntries();
    }

    @DeleteMapping("/{id}")
    public void deleteEntry(@PathVariable Long id) {
        entryService.deleteEntry(id);
    }

    @GetMapping("/report")
    public Map<String, Double> getReport() {
        Map<String, Double> report = new HashMap<>();
        report.put("income", entryService.getIncome());
        report.put("expense", entryService.getExpense());
        report.put("balance", entryService.getBalance());
        return report;
    }
}
