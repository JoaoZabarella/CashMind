document.addEventListener('DOMContentLoaded', function () {
    // Gráfico de Distribuição (Donut)
    const ctxDist = document.getElementById('distribuicaoChart');

    if (ctxDist && typeof distribuicaoData !== 'undefined') {
        new Chart(ctxDist, {
            type: 'doughnut',
            data: {
                labels: Array.from(distribuicaoData.labels),
                datasets: [{
                    data: Array.from(distribuicaoData.values),
                    backgroundColor: ['#4285F4', '#5AD8E6', '#FF9A56', '#FFC107', '#28A745', '#6F42C1']
                }]
            },
            options: {
                responsive: true,
                plugins: {
                    legend: {
                        position: 'top',
                    }
                }
            }
        });
    }

    // Gráfico de Evolução Mensal (Line)
    const ctxEvol = document.getElementById('evolucaoChart');

    if (ctxEvol && typeof evolucaoData !== 'undefined') {
        new Chart(ctxEvol, {
            type: 'line',
            data: {
                labels: Array.from(evolucaoData.meses),
                datasets: [
                    {
                        label: 'Receitas',
                        data: Array.from(evolucaoData.receitas),
                        borderColor: '#5AD8E6',
                        backgroundColor: 'rgba(90, 216, 230, 0.1)',
                        tension: 0.4
                    },
                    {
                        label: 'Despesas',
                        data: Array.from(evolucaoData.despesas),
                        borderColor: '#FF9A56',
                        backgroundColor: 'rgba(255, 154, 86, 0.1)',
                        tension: 0.4
                    }
                ]
            },
            options: {
                responsive: true,
                plugins: {
                    legend: {
                        position: 'top',
                    }
                },
                scales: {
                    y: {
                        beginAtZero: true,
                        grid: {
                            color: '#E0E0E0'
                        }
                    },
                    x: {
                        grid: {
                            color: '#E0E0E0'
                        }
                    }
                }
            }
        });
    }
});

// Função para atualizar campos de período
function updatePeriodo(value) {
    const customFields = document.getElementById('periodo-custom');
    const customFieldsFim = document.getElementById('periodo-custom-fim');

    if (value === 'personalizado') {
        customFields.style.display = 'block';
        customFieldsFim.style.display = 'block';
    } else {
        customFields.style.display = 'none';
        customFieldsFim.style.display = 'none';
    }
}
