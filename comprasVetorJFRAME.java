public class JCompra extends javax.swing.JFrame {
double[] compras = new double[10];
   
    public void addCompras(double valor){
        for(int i = 0; i < compras.length; i++){
            if(compras[i] == 0){
                compras[i] = valor;
                break;
            }
        }
    }
   
    public double getTotal(){
        double total = 0;
        for(int i = 0; i < compras.length; i++){
            if(compras[i] > 0){
                total += compras[i];
            }
        }
        return total;
    }
   
    public void limparCampos(){
        txtQuant.setText("");
        txtQuant.requestFocus();
    }  


private void btnCalcularActionPerformed(java.awt.event.ActionEvent evt) {                                            
        double calculo = 0;
        double Quant = Double.parseDouble(txtQuant.getText());
        
        switch (cbxProd.getSelectedIndex()){
            case 0 -> {
                calculo = Quant * 35.50;
}
            case 1 -> {
                calculo = Quant * 45.90;
                }
            case 2 -> {
                calculo = Quant * 80.99;
                }
        }
      lblValor.setText("Preço: R$ "+calculo);
      
    }   



                            
        int produto = cbxProd.getSelectedIndex();
        int quantidade = Integer.parseInt(txtQuant.getText());
        double total = 0;
       
        switch(produto){
            case 0:
                //camisa
                total = quantidade * 35.50;                
                break;
            case 1:
                //calça
                total = quantidade * 45.90;
                break;
            case 2:
                //sapato
                total = quantidade * 80.99;
                break;
        }
        addCompras(total);
        lblResultado.setText("Produto adicionado");
                                          

    }                                      

private void lblFinalActionPerformed(java.awt.event.ActionEvent evt) {                                         
         lblResultado.setText("Compras Finalizada, Total: "+getTotal());
        limparCampos();
    }            