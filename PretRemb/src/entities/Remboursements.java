/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package entities;
import java.util.Date;


/**
 *
 * @author CODE212 Student
 */
public class Remboursements {
    private int id_remb ; 
    private int  id_pret ;
    private double montant_paye ;
    private Date date_paiement  ;

    public Remboursements() {
    }

    public Remboursements(int id_remb, int id_pret, double montant_paye, Date date_paiement) {
        this.id_remb = id_remb;
        this.id_pret = id_pret;
        this.montant_paye = montant_paye;
        this.date_paiement = date_paiement;
    }

    public Remboursements(int id_pret, double montant_paye, Date date_paiement) {
        this.id_pret = id_pret;
        this.montant_paye = montant_paye;
        this.date_paiement = date_paiement;
    }
    
    

    public int getId_remb() {
        return id_remb;
    }

    public void setId_remb(int id_remb) {
        this.id_remb = id_remb;
    }

    public int getId_pret() {
        return id_pret;
    }

    public void setId_pret(int id_pret) {
        this.id_pret = id_pret;
    }

    public double getMontant_paye() {
        return montant_paye;
    }

    public void setMontant_paye(double montant_paye) {
        this.montant_paye = montant_paye;
    }

    public Date getDate_paiement() {
        return date_paiement;
    }

    public void setDate_paiement(Date date_paiement) {
        this.date_paiement = date_paiement;
    }
    
    
    
}
