package pack2;

public class ExercitiuMetodeNonStatice {

    public static void main(String[] args) {
        int j = 5, v=2, p=1;
        //apelarea metodei nestatice
        AiciCreamMetNonStat numeMetNon = new AiciCreamMetNonStat();
        int rezultat = numeMetNon.suma(j,v,p);

        System.out.println("Suma este egala cu "+ rezultat);
    }

}
