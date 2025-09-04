public class Emenda {
    
    private String autor;
    private String tipoEmenda;
    private String localidadeEmenda;
    private int anoEmenda;
    private String codigoEmenda;
    private float valorEmendaEmpenhado;
    private float valorEmendaLiquidado;
    private float valorEmendaPago;
    private float valorPagoInscrito;
    private float valorPagarPago;
    private float valorCancelado;
    private String funcao;
    private String programa;
    private String planoOrcamentario;
    private String subfuncao;
    private String acao;

    public Emenda() {

    }

    public Emenda(String autor, String tipoEmenda, String localidadeEmenda, int anoEmenda, String codigoEmenda,
                  float valorEmendaEmpenhado, float valorEmendaLiquidado, float valorEmendaPago, float valorPagoInscrito,
                  float valorPagarPago, float valorCancelado, String funcao, String programa, String planoOrcamentario,
                  String subfuncao, String acao) {
        this.autor = autor;
        this.tipoEmenda = tipoEmenda;
        this.localidadeEmenda = localidadeEmenda;
        this.anoEmenda = anoEmenda;
        this.codigoEmenda = codigoEmenda;
        this.valorEmendaEmpenhado = valorEmendaEmpenhado;
        this.valorEmendaLiquidado = valorEmendaLiquidado;
        this.valorEmendaPago = valorEmendaPago;
        this.valorPagoInscrito = valorPagoInscrito;
        this.valorPagarPago = valorPagarPago;
        this.valorCancelado = valorCancelado;
        this.funcao = funcao;
        this.programa = programa;
        this.planoOrcamentario = planoOrcamentario;
        this.subfuncao = subfuncao;
        this.acao = acao;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getTipoEmenda() {
        return tipoEmenda;
    }

    public void setTipoEmenda(String tipoEmenda) {
        this.tipoEmenda = tipoEmenda;
    }

    public String getLocalidadeEmenda() {
        return localidadeEmenda;
    }

    public void setLocalidadeEmenda(String localidadeEmenda) {
        this.localidadeEmenda = localidadeEmenda;
    }

    public int getAnoEmenda() {
        return anoEmenda;
    }

    public void setAnoEmenda(int anoEmenda) {
        this.anoEmenda = anoEmenda;
    }

    public String getCodigoEmenda() {
        return codigoEmenda;
    }

    public void setCodigoEmenda(String codigoEmenda) {
        this.codigoEmenda = codigoEmenda;
    }

    public float getValorEmendaEmpenhado() {
        return valorEmendaEmpenhado;
    }

    public void setValorEmendaEmpenhado(float valorEmendaEmpenhado) {
        this.valorEmendaEmpenhado = valorEmendaEmpenhado;
    }

    public float getValorEmendaLiquidado() {
        return valorEmendaLiquidado;
    }

    public void setValorEmendaLiquidado(float valorEmendaLiquidado) {
        this.valorEmendaLiquidado = valorEmendaLiquidado;
    }

    public float getValorEmendaPago() {
        return valorEmendaPago;
    }

    public void setValorEmendaPago(float valorEmendaPago) {
        this.valorEmendaPago = valorEmendaPago;
    }

    public float getValorPagoInscrito() {
        return valorPagoInscrito;
    }

    public void setValorPagoInscrito(float valorPagoInscrito) {
        this.valorPagoInscrito = valorPagoInscrito;
    }

    public float getValorPagarPago() {
        return valorPagarPago;
    }

    public void setValorPagarPago(float valorPagarPago) {
        this.valorPagarPago = valorPagarPago;
    }

    public float getValorCancelado() {
        return valorCancelado;
    }

    public void setValorCancelado(float valorCancelado) {
        this.valorCancelado = valorCancelado;
    }

    public String getFuncao() {
        return funcao;
    }

    public void setFuncao(String funcao) {
        this.funcao = funcao;
    }

    public String getPrograma() {
        return programa;
    }

    public void setPrograma(String programa) {
        this.programa = programa;
    }

    public String getPlanoOrcamentario() {
        return planoOrcamentario;
    }

    public void setPlanoOrcamentario(String planoOrcamentario) {
        this.planoOrcamentario = planoOrcamentario;
    }

    public String getSubfuncao() {
        return subfuncao;
    }

    public void setSubfuncao(String subfuncao) {
        this.subfuncao = subfuncao;
    }

    public String getAcao() {
        return acao;
    }

    public void setAcao(String acao) {
        this.acao = acao;
    }
}