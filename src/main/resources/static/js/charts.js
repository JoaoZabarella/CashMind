// Dashboard Pie Chart
document.addEventListener('DOMContentLoaded', function() {
    const ctx = document.getElementById('pieChart');
    
    if (ctx && typeof distribuicaoData !== 'undefined') {
        new Chart(ctx, {
            type: 'pie',
            data: {
                labels: Array.from(distribuicaoData.labels),
                datasets: [{
                    data: Array.from(distribuicaoData.values),
                    backgroundColor: [
                        '#4285F4',  // Moradia - Azul
                        '#5AD8E6',  // Alimentação - Ciano
                        '#FF9A56',  // Lazer - Laranja
                        '#FFC107',  // Transporte - Amarelo
                        '#28A745',  // Saúde - Verde
                        '#6F42C1',  // Educação - Roxo
                        '#6C757D'   // Outros - Cinza
                    ]
                }]
            },
            options: {
                responsive: true,
                plugins: {
                    legend: {
                        position: 'bottom',
                    },
                    tooltip: {
                        callbacks: {
                            label: function(context) {
                                let label = context.label || '';
                                if (label) {
                                    label += ': ';
                                }
                                label += 'R$ ' + context.parsed.toFixed(2);
                                return label;
                            }
                        }
                    }
                }
            }
        });
    }
});
