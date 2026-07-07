import { useEffect, useRef } from "react";
import mermaid from "mermaid";

interface Props {
    chart: string;
}

mermaid.initialize({
    startOnLoad: false,
    theme: "default",
});

export default function MermaidDiagram({ chart }: Props) {

    const ref = useRef<HTMLDivElement>(null);

    useEffect(() => {

        if (!ref.current) return;

        const id = "mermaid-" + crypto.randomUUID();

        mermaid.render(id, chart)
            .then(({ svg }) => {

                if (ref.current) {

                    ref.current.innerHTML = svg;

                }

            })
            .catch(() => {

                if (ref.current) {

                    ref.current.innerHTML =
                        "<pre>Unable to render Mermaid diagram.</pre>";

                }

            });

    }, [chart]);

    return <div ref={ref} />;

}