package dev.vexelray.demo.cruncher.core;

/**
 * The withers of {@link dev.vexelray.demo.cruncher.core.Pipeline.State}: one per component, each a copy with that
 * component replaced. Written by the processor for its {@code @Withers}; never edit it.
 */
@javax.annotation.processing.Generated("dev.vexelray.framework.processor.VexelProcessor")
interface PipelineStateWithers {

    dev.vexelray.demo.cruncher.core.graph.Graph graph();

    dev.vexelray.demo.cruncher.core.graph.Rails rails();

    int focus();

    dev.vexelray.demo.cruncher.core.Level level();

    int last();

    java.util.Map<java.lang.Integer,java.lang.String> texts();

    java.util.Map<java.lang.Integer,java.lang.Long> asked();

    java.util.Map<java.lang.Integer,dev.vexelray.demo.cruncher.core.Messages.Preview> previews();

    java.util.Set<java.lang.Integer> hidden();

    java.util.Map<java.lang.Integer,dev.vexelray.demo.cruncher.core.Messages.Evaluation> values();

    /** This, with {@code graph} replaced by {@code value}. */
    default dev.vexelray.demo.cruncher.core.Pipeline.State withGraph(dev.vexelray.demo.cruncher.core.graph.Graph value) {
        return new dev.vexelray.demo.cruncher.core.Pipeline.State(value, rails(), focus(), level(), last(), texts(), asked(), previews(), hidden(), values());
    }

    /** This, with {@code rails} replaced by {@code value}. */
    default dev.vexelray.demo.cruncher.core.Pipeline.State withRails(dev.vexelray.demo.cruncher.core.graph.Rails value) {
        return new dev.vexelray.demo.cruncher.core.Pipeline.State(graph(), value, focus(), level(), last(), texts(), asked(), previews(), hidden(), values());
    }

    /** This, with {@code focus} replaced by {@code value}. */
    default dev.vexelray.demo.cruncher.core.Pipeline.State withFocus(int value) {
        return new dev.vexelray.demo.cruncher.core.Pipeline.State(graph(), rails(), value, level(), last(), texts(), asked(), previews(), hidden(), values());
    }

    /** This, with {@code level} replaced by {@code value}. */
    default dev.vexelray.demo.cruncher.core.Pipeline.State withLevel(dev.vexelray.demo.cruncher.core.Level value) {
        return new dev.vexelray.demo.cruncher.core.Pipeline.State(graph(), rails(), focus(), value, last(), texts(), asked(), previews(), hidden(), values());
    }

    /** This, with {@code last} replaced by {@code value}. */
    default dev.vexelray.demo.cruncher.core.Pipeline.State withLast(int value) {
        return new dev.vexelray.demo.cruncher.core.Pipeline.State(graph(), rails(), focus(), level(), value, texts(), asked(), previews(), hidden(), values());
    }

    /** This, with {@code texts} replaced by {@code value}. */
    default dev.vexelray.demo.cruncher.core.Pipeline.State withTexts(java.util.Map<java.lang.Integer,java.lang.String> value) {
        return new dev.vexelray.demo.cruncher.core.Pipeline.State(graph(), rails(), focus(), level(), last(), value, asked(), previews(), hidden(), values());
    }

    /** This, with {@code asked} replaced by {@code value}. */
    default dev.vexelray.demo.cruncher.core.Pipeline.State withAsked(java.util.Map<java.lang.Integer,java.lang.Long> value) {
        return new dev.vexelray.demo.cruncher.core.Pipeline.State(graph(), rails(), focus(), level(), last(), texts(), value, previews(), hidden(), values());
    }

    /** This, with {@code previews} replaced by {@code value}. */
    default dev.vexelray.demo.cruncher.core.Pipeline.State withPreviews(java.util.Map<java.lang.Integer,dev.vexelray.demo.cruncher.core.Messages.Preview> value) {
        return new dev.vexelray.demo.cruncher.core.Pipeline.State(graph(), rails(), focus(), level(), last(), texts(), asked(), value, hidden(), values());
    }

    /** This, with {@code hidden} replaced by {@code value}. */
    default dev.vexelray.demo.cruncher.core.Pipeline.State withHidden(java.util.Set<java.lang.Integer> value) {
        return new dev.vexelray.demo.cruncher.core.Pipeline.State(graph(), rails(), focus(), level(), last(), texts(), asked(), previews(), value, values());
    }

    /** This, with {@code values} replaced by {@code value}. */
    default dev.vexelray.demo.cruncher.core.Pipeline.State withValues(java.util.Map<java.lang.Integer,dev.vexelray.demo.cruncher.core.Messages.Evaluation> value) {
        return new dev.vexelray.demo.cruncher.core.Pipeline.State(graph(), rails(), focus(), level(), last(), texts(), asked(), previews(), hidden(), value);
    }
}
