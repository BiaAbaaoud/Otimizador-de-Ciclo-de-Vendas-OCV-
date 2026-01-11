import pandas as pd
import random
from datetime import datetime, timedelta

def gerar_dados_ocv():
    leads = []
    vendedores = ['Ana Paula', 'Lucas Rocha', 'Beatriz Silva']
    
    for i in range(1, 101): # 100 Negócios
        id_lead = f"DEAL-{i:03}"
        vendedor = random.choice(vendedores)
        valor = random.uniform(5000, 50000)
        
        # Simulando tempo em cada fase (O PROBLEMA ESTÁ NA PROPOSTA!)
        tempo_prospeccao = random.randint(1, 5)
        tempo_demo = random.randint(2, 7)
        tempo_proposta = random.randint(15, 30) # GARGALO AQUI!
        
        leads.append({'Lead': id_lead, 'Vendedor': vendedor, 'Fase': 'Prospecção', 'Dias': tempo_prospeccao, 'Valor': valor})
        leads.append({'Lead': id_lead, 'Vendedor': vendedor, 'Fase': 'Demonstração', 'Dias': tempo_demo, 'Valor': valor})
        leads.append({'Lead': id_lead, 'Vendedor': vendedor, 'Fase': 'Proposta', 'Dias': tempo_proposta, 'Valor': valor})

    df = pd.DataFrame(leads)
    df.to_csv('pipeline_vendas.csv', index=False)
    print("✅ Dados do CRM exportados para 'pipeline_vendas.csv'")

if __name__ == "__main__":
    gerar_dados_ocv()