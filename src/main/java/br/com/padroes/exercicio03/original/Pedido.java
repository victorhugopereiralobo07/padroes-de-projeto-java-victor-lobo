package br.com.padroes.exercicio03.original;
public class Pedido {
    private final int id;
    private final String email, telefone;
    private String status = "CRIADO";
    private final EmailService emailService = new EmailService();
    private final SmsService smsService = new SmsService();
    private final PainelService painelService = new PainelService();
    public Pedido(int id, String email, String telefone) { this.id = id; this.email = email; this.telefone = telefone; }
    public void alterarStatus(String novoStatus) {
        status = novoStatus;
        String mensagem = "Pedido " + id + ": " + status;
        emailService.enviar(email, mensagem);
        smsService.enviar(telefone, mensagem);
        painelService.atualizar(id, status);
    }
}
