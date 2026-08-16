package client;

import domm.Message;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class MessageTableModel extends AbstractTableModel{
    List<Message> poruke = new ArrayList<>();
    String[] cols = {"Posiljalac", "Primalac", "Tekst", "Vreme"};
    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss");

    public void setPoruke(List<Message> poruke) {
        this.poruke = poruke;
    }

    @Override
    public int getRowCount() { 
        return poruke.size(); 
    }

    @Override
    public int getColumnCount() { 
        return cols.length; 
    }

    @Override
    public String getColumnName(int column) { 
        return cols[column]; 
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Message m = poruke.get(rowIndex);
        return switch (columnIndex) {
            case 0 -> m.getPosiljalac().getEmail();
            case 1 -> m.getPrimalac().getEmail();
            case 2 -> m.getTekst();
            case 3 -> m.getVreme().format(FORMAT);
            default -> throw new AssertionError();
        };
    }
}
