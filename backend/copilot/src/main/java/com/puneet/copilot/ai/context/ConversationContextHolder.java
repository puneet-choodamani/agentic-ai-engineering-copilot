package com.puneet.copilot.ai.context;

public final class ConversationContextHolder {

    private static final ThreadLocal<ConversationContext> CONTEXT = new ThreadLocal<>();

    private ConversationContextHolder(){

    }

    public static void set(ConversationContext context){
        CONTEXT.set(context);

    }

    public static ConversationContext get() {
        return CONTEXT.get();
    }

    public static void clear(){
        CONTEXT.remove();
    }
}