// ===========================================
// SISTEMA GESTÃO - FRONTEND COMPLETO
// script.js
// ===========================================

const API_URL = "http://localhost:3306";

// ===========================================
// INICIALIZAÇÃO
// ===========================================
document.addEventListener("DOMContentLoaded", () => {
    console.log("Sistema iniciado.");
    carregarDataAtual();
    limparCampos();
});

// ===========================================
// UTILITÁRIOS
// ===========================================
function $(id) {
    return document.getElementById(id);
}

function mostrarMensagem(msg, tipo = "sucesso") {
    const area = $("mensagem");

    area.innerText = msg;
    area.style.display = "block";
    area.style.padding = "10px";
    area.style.marginTop = "15px";
    area.style.borderRadius = "8px";

    if (tipo === "erro") {
        area.style.background = "#ffdddd";
        area.style.color = "#a10000";
    } else {
        area.style.background = "#ddffdd";
        area.style.color = "#006600";
    }

    setTimeout(() => {
        area.style.display = "none";
    }, 4000);
}

function limparCampos() {
    const campos = document.querySelectorAll("input, select, textarea");

    campos.forEach(campo => {
        if (campo.type !== "button" && campo.type !== "submit") {
            campo.value = "";
        }
    });
}

function carregarDataAtual() {
    const hoje = new Date();
    const data = hoje.toISOString().split("T")[0];

    if ($("data_inicio")) {
        $("data_inicio").value = data;
    }
}

// ===========================================
// VALIDAÇÕES
// ===========================================
function validarEmail(email) {
    return email.includes("@") && email.includes(".");
}

function validarCPF(cpf) {
    return cpf.length === 11;
}

function campoVazio(valor) {
    return valor.trim() === "";
}

// ===========================================
// CADASTRAR USUÁRIO
// ===========================================
async function cadastrarUsuario() {

    const nome = $("nome").value;
    const cpf = $("cpf").value;
    const email = $("email").value;
    const cargo = $("cargo").value;
    const login = $("login").value;
    const senha = $("senha").value;

    if (
        campoVazio(nome) ||
        campoVazio(cpf) ||
        campoVazio(email) ||
        campoVazio(login) ||
        campoVazio(senha)
    ) {
        mostrarMensagem("Preencha todos os campos.", "erro");
        return;
    }

    if (!validarCPF(cpf)) {
        mostrarMensagem("CPF inválido.", "erro");
        return;
    }

    if (!validarEmail(email)) {
        mostrarMensagem("Email inválido.", "erro");
        return;
    }

    const usuario = {
        nome,
        cpf,
        email,
        cargo,
        login,
        senha
    };

    try {
        const resposta = await fetch(`${API_URL}/usuarios`, {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(usuario)
        });

        const retorno = await resposta.text();

        mostrarMensagem("Usuário cadastrado com sucesso!");
        console.log(retorno);

        limparCampos();

    } catch (erro) {
        mostrarMensagem("Erro ao cadastrar usuário.", "erro");
        console.error(erro);
    }
}

// ===========================================
// CADASTRAR PROJETO
// ===========================================
async function cadastrarProjeto() {

    const nome = $("projeto_nome").value;
    const descricao = $("descricao").value;
    const gerente_id = $("gerente_id").value;
    const status = $("status").value;
    const data_inicio = $("data_inicio").value;

    if (
        campoVazio(nome) ||
        campoVazio(gerente_id)
    ) {
        mostrarMensagem("Preencha os campos do projeto.", "erro");
        return;
    }

    const projeto = {
        nome,
        descricao,
        gerente_id: Number(gerente_id),
        status,
        data_inicio
    };

    try {
        const resposta = await fetch(`${API_URL}/projetos`, {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(projeto)
        });

        const retorno = await resposta.text();

        mostrarMensagem("Projeto cadastrado com sucesso!");
        console.log(retorno);

        limparCampos();

    } catch (erro) {
        mostrarMensagem("Erro ao cadastrar projeto.", "erro");
        console.error(erro);
    }
}

// ===========================================
// LISTAR USUÁRIOS
// ===========================================
async function listarUsuarios() {

    try {
        const resposta = await fetch(`${API_URL}/usuarios`);
        const usuarios = await resposta.json();

        const tabela = $("resultado");
        tabela.innerHTML = "";

        usuarios.forEach(u => {
            tabela.innerHTML += `
                <tr>
                    <td>${u.id}</td>
                    <td>${u.nome}</td>
                    <td>${u.email}</td>
                    <td>${u.cargo}</td>
                </tr>
            `;
        });

    } catch (erro) {
        mostrarMensagem("Erro ao listar usuários.", "erro");
    }
}

// ===========================================
// LOGIN
// ===========================================
async function loginSistema() {

    const login = $("login_usuario").value;
    const senha = $("login_senha").value;

    if (campoVazio(login) || campoVazio(senha)) {
        mostrarMensagem("Informe login e senha.", "erro");
        return;
    }

    const dados = {
        login,
        senha
    };

    try {
        const resposta = await fetch(`${API_URL}/login`, {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(dados)
        });

        const retorno = await resposta.text();

        if (retorno.includes("sucesso")) {
            mostrarMensagem("Login realizado!");
        } else {
            mostrarMensagem("Login inválido.", "erro");
        }

    } catch (erro) {
        mostrarMensagem("Erro no login.", "erro");
    }
}

// ===========================================
// EXCLUIR USUÁRIO
// ===========================================
async function excluirUsuario(id) {

    if (!confirm("Deseja excluir este usuário?")) return;

    try {
        await fetch(`${API_URL}/usuarios/${id}`, {
            method: "DELETE"
        });

        mostrarMensagem("Usuário excluído.");
        listarUsuarios();

    } catch (erro) {
        mostrarMensagem("Erro ao excluir.", "erro");
    }
}

// ===========================================
// MODO ESCURO
// ===========================================
function alternarTema() {
    document.body.classList.toggle("dark");
}

// ===========================================
// RELÓGIO
// ===========================================
setInterval(() => {

    const agora = new Date();

    const hora =
        agora.getHours().toString().padStart(2, "0") + ":" +
        agora.getMinutes().toString().padStart(2, "0") + ":" +
        agora.getSeconds().toString().padStart(2, "0");

    if ($("relogio")) {
        $("relogio").innerText = hora;
    }

}, 1000);

// ===========================================
// FIM
// ===========================================