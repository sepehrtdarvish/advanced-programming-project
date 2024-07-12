package ir.ac.kntu;

import java.time.LocalDate;
import java.time.Period;

public class BonusFundTransaction {
    private InvestmentFund investmentFund;
    private LocalDate date;
    private int paid;

    public BonusFundTransaction(InvestmentFund investmentFund){
        setInvestmentFund(investmentFund);
        date = LocalDate.now();
        paid = 0;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public InvestmentFund getInvestmentFund() {
        return investmentFund;
    }

    public void setInvestmentFund(InvestmentFund investmentFund) {
        this.investmentFund = investmentFund;
    }

    public void paidPlus(){
        this.paid += 1;
    }

    public int getPaid() {
        return paid;
    }



    public int getFullMonthsPassed() {
        LocalDate currentDate = LocalDate.now();
        Period period = Period.between(date, currentDate);
        return period.getYears() * 12 + period.getMonths();
    }

    public void string(){
        System.out.println(investmentFund.getName() + "\n" + investmentFund.getAccCreaDate() + "\n" + "locked in: " + date);
    }
}
