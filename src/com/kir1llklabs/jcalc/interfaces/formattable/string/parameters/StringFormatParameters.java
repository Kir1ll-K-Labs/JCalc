package com.kir1llklabs.jcalc.interfaces.formattable.string.parameters;

public final class StringFormatParameters {
    private Notations parsingNotation;
    private Boolean exponential;

    private StringFormatParameters(Builder builder){
        this.parsingNotation=builder.parsingNotation;
        this.exponential=builder.exponential;
    }

    public Notations getParsingNotation(){
        return this.parsingNotation;
    }

    public Boolean isExponential(){
        return this.exponential;
    }

    public static  Builder getBuilder(){
        return new Builder();
    }

    public static class Builder {
        public Notations parsingNotation=Notations.INFIX;
        public Boolean exponential=false;

        public StringFormatParameters build(){
            return new StringFormatParameters(this);
        }

        public Builder setParsingNotation(Notations notation){
            this.parsingNotation=notation;
            return this;
        }
        public Builder isExponential(Boolean bool){
            this.exponential=bool;
            return this;
        }
    }
}
