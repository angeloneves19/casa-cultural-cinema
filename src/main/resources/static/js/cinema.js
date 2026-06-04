/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/JavaScript.js to edit this template
 */
function setCookie(nome, valor, dias) {
    var expira = new Date();
    expira.setTime(expira.getTime() + (dias * 24 * 60 * 60 * 1000));
    document.cookie = nome + "=" + valor + ";expires=" + expira.toUTCString() + ";path=/";
}

function getCookie(nome) {
    var nomeEq = nome + "=";
    var cookies = document.cookie.split(';');
    for (var i = 0; i < cookies.length; i++) {
        var c = cookies[i].trim();
        if (c.indexOf(nomeEq) === 0) {
            return c.substring(nomeEq.length, c.length);
        }
    }
    return null;
}

// ==========================================
// APLICAR TEMA SALVO NO COOKIE
// ==========================================

function aplicarTema() {
    var tema = getCookie('tema');
    if (tema === 'light') {
        $('body').addClass('light-mode');
        $('#btn-tema').text('🌙 Dark Mode');
    } else {
        $('body').removeClass('light-mode');
        $('#btn-tema').text('☀️ Light Mode');
    }
}

// ==========================================
// DOCUMENT READY
// ==========================================

$(document).ready(function () {
    aplicarTema();

    $(document).on('click', '#btn-tema', function () {
        var tema = getCookie('tema');
        if (tema === 'light') {
            setCookie('tema', 'dark', 30);
        } else {
            setCookie('tema', 'light', 30);
        }
        aplicarTema();
    });

    $(document).on('click', '.btn-deletar-filme', function () {
        const id = $(this).data('id');
        const titulo = $(this).data('titulo');

        if (confirm('Tem certeza que deseja excluir o filme "' + titulo + '"?')) {
            $.ajax({
                url: '/api/filmes/' + id,
                type: 'DELETE',
                success: function () {
                    alert('Filme excluído com sucesso!');
                    window.location.href = '/filmes';
                },
                error: function () {
                    alert('Erro ao excluir o filme!');
                }
            });
        }
    });

    $(document).on('click', '.btn-deletar-analise', function () {
        const id = $(this).data('id');

        if (confirm('Tem certeza que deseja excluir esta análise?')) {
            $.ajax({
                url: '/api/analises/' + id,
                type: 'DELETE',
                success: function () {
                    alert('Análise excluída com sucesso!');
                    location.reload();
                },
                error: function () {
                    alert('Erro ao excluir a análise!');
                }
            });
        }
    });

});