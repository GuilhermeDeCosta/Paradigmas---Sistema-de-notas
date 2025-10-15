(ns atividades.ex01)

(defn classificacao [nota]
    (cond
        (>= nota 90) "A"
        (>= nota 80) "B"
        (>= nota 70) "C"
        (>= nota 60) "D"
        :else "F"))

(defn media_geral [media]
    (if (>= media 80)
        "Turma excelente!"
    (if (>= media 60)
        "Bom desempenho!"
        "É necessário melhorar!")))

(defn numero [mensagem]
    (println mensagem)
    (flush)
    (Double/parseDouble (read-line)))

(defn string [mensagem]
    (println mensagem)
    (flush)
    (read-line))

(defn -main []
    (let [alunos (int (numero "Quantos alunos tem na turma?"))]
        (loop [i 1
            soma 0.0
            aprovados 0]
            (if (> i alunos)
                (let [media (/ soma alunos)]
                    (println "\nMédia da turma:" media)
                    (println "Aprovados:" aprovados)
                    (println "Desempenho Geral:" (media_geral media)))
                (let [nome (string (str "\nNome do aluno " i ":"))
                        nota (numero "Nota:")
                        conceito (classificacao nota)
                        somar_nota (+ soma nota)
                        aprovados_alunos (if (>= nota 60) (inc aprovados) aprovados)]
                    (println (str nome " - Conceito: " conceito))
                    (recur (inc i) somar_nota aprovados_alunos)
                )
            )
        )
    )
)
