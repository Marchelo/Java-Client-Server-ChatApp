package domm;

import java.io.Serializable;
import java.time.LocalDateTime;

public class Message implements Serializable{
    int id;
    User posiljalac;
    User primalac;
    String tekst;
    LocalDateTime vreme;

    public Message() {}

    public Message(int id, User posiljalac, User primalac, String tekst, LocalDateTime vreme) {
        this.id = id;
        this.posiljalac = posiljalac;
        this.primalac = primalac;
        this.tekst = tekst;
        this.vreme = vreme;
    }
    public Message(User posiljalac, User primalac, String tekst, LocalDateTime vreme) {
        this.posiljalac = posiljalac;
        this.primalac = primalac;
        this.tekst = tekst;
        this.vreme = vreme;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public User getPosiljalac() {
        return posiljalac;
    }

    public void setPosiljalac(User posiljalac) {
        this.posiljalac = posiljalac;
    }

    public User getPrimalac() {
        return primalac;
    }

    public void setPrimalac(User primalac) {
        this.primalac = primalac;
    }

    public String getTekst() {
        return tekst;
    }

    public void setTekst(String tekst) {
        this.tekst = tekst;
    }

    public LocalDateTime getVreme() {
        return vreme;
    }

    public void setVreme(LocalDateTime vreme) {
        this.vreme = vreme;
    }
    
}
