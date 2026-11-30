class Cashier {
    HashMap<Integer,Integer> map;
    int nthCustomer;
    int n;
    int discount;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        map=new HashMap<>();
        nthCustomer=0;
        this.n=n;
        this.discount=discount;
        for(int i=0;i<products.length;i++){
            map.put(products[i],prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        nthCustomer++;
        double bill=0;
        for(int i=0;i<product.length;i++){
            bill+=(map.get(product[i])*amount[i]);
        }
        if(nthCustomer==n){
            bill=bill * ((100-discount)/100.0);
            nthCustomer=0;
        }
        return bill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */