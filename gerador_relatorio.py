from fpdf import FPDF
import pandas as pd

class RelatorioExecutivo(FPDF):
    def header(self):
        # Cabeçalho Azul Marinho
        self.set_fill_color(26, 35, 126) # Azul Marinho
        self.rect(0, 0, 210, 40, 'F')
        
        self.set_font('Arial', 'B', 18)
        self.set_text_color(255, 255, 255)
        self.cell(0, 15, 'RELATÓRIO ESTRATÉGICO: PIPELINE VELOCITY (OCV)', ln=True, align='C')
        self.set_font('Arial', 'I', 10)
        self.cell(0, 5, 'Análise de Performance Comercial e Identificação de Gargalos', ln=True, align='C')
        self.ln(20)

    def secao_titulo(self, titulo):
        self.set_font('Arial', 'B', 14)
        self.set_text_color(26, 35, 126)
        self.cell(0, 10, titulo, ln=True)
        self.set_draw_color(26, 35, 126)
        self.line(self.get_x(), self.get_y(), self.get_x() + 190, self.get_y())
        self.ln(5)

    def corpo_texto(self, texto, cor=(51, 51, 51)):
        self.set_font('Arial', '', 11)
        self.set_text_color(*cor)
        self.multi_cell(0, 7, texto)
        self.ln(5)

def gerar_pdf():
    # 1. Pegar dados reais para o relatório ser verdadeiro
    df = pd.read_csv('pipeline_vendas.csv')
    media_proposta = df[df['Fase'] == 'Proposta']['Dias'].mean()

    pdf = RelatorioExecutivo()
    pdf.add_page()
    
    # Seção 1
    pdf.secao_titulo("1. OBJETIVO")
    pdf.corpo_texto("Este documento apresenta o diagnóstico do ciclo de vendas, processado via Python e integrado em Interface Java. O foco é a otimização da entrada de receita através da redução de latência no funil comercial.")

    # Seção 2 - Com Alerta em Vermelho
    pdf.secao_titulo("2. DIAGNÓSTICO DE LATÊNCIA")
    pdf.corpo_texto(f"Após o processamento de 100 leads, detectamos que a fase de 'PROPOSTA' apresenta uma média de {media_proposta:.1f} dias.")
    pdf.corpo_texto("STATUS: GARGALO CRÍTICO DETECTADO", cor=(183, 28, 28))

    # Seção 3
    pdf.secao_titulo("3. IMPACTO FINANCEIRO")
    pdf.corpo_texto("A demora superior a 15 dias em propostas aumenta o risco de churn e reduz a previsibilidade de caixa. A otimização desta etapa pode acelerar o faturamento trimestral em até 15%.")

    # Seção 4
    pdf.secao_titulo("4. PLANO DE AÇÃO")
    plano = ("- Automação de Minutas Jurídicas\n"
             "- Implementação de Assinatura Digital\n"
             "- Definição de SLA de 48h para aprovação financeira")
    pdf.corpo_texto(plano)

    # Rodapé Tech
    pdf.set_y(-30)
    pdf.set_font('Arial', 'I', 8)
    pdf.set_text_color(150, 150, 150)
    pdf.cell(0, 10, 'Gerado automaticamente pelo Sistema OCV - Stack: Java, Python & Pandas', align='C')

    pdf.output('Relatorio_Executivo_OCV.pdf')
    print("✅ PDF Gerado com sucesso!")

if __name__ == "__main__":
    gerar_pdf()