package com.kir1llklabs.jcalc.formula.registry;

import java.util.ArrayList;
import java.util.HashMap;
import com.kir1llklabs.jcalc.formula.AbstractFormula;
import com.kir1llklabs.jcalc.formula.Formula;
import com.kir1llklabs.jcalc.interfaces.cachable.Cachable;

public class FormulaRegistry {
    private HashMap<String,Formula> innerAbstractFormulaStorage;
    private ArrayList<Formula> noNameFormula;

    public FormulaRegistry(){
        this.innerAbstractFormulaStorage=new HashMap<>();
        this.noNameFormula=new ArrayList<>();
    }

    public Boolean hasFormula(String name){
        return this.innerAbstractFormulaStorage.containsKey(name);
    }

    public AbstractFormula getFormula(String name){
        return this.innerAbstractFormulaStorage.get(name);
    }

    public void deleteAbstractFormula(String name){
        if (hasFormula(name)){
            this.innerAbstractFormulaStorage.remove(name);
        }
    }

    private void bindAbstractFormulaDependencies(String name,Formula abstractFormula){
        findAllDependenciesByFormula(name, abstractFormula);

        abstractFormula.onAfterRun.bind(
            (AbstractFormula f)->{
                
                findAllDependenciesByFormula(name, abstractFormula);
            }
        );
    }


    private void findAllDependenciesByFormula(String name,Formula AbstractFormula){
        for (String otherfname:this.innerAbstractFormulaStorage.keySet()){
            Formula obj = this.innerAbstractFormulaStorage.get(otherfname);
            if (obj.getInnerVars().containsKey(name)){
                if (obj instanceof Cachable){
                    Cachable cachable = (Cachable) obj;
                    System.out.println("Cleared "+name);
                    cachable.clearCachedNumber();
                }
                findAllDependenciesByFormula(otherfname, obj);
            }
        }
        for (Formula formula:this.noNameFormula){
            if (formula.getInnerVars().containsKey(name)){
                if (formula instanceof Cachable){
                    Cachable cachable = (Cachable) formula;
                    cachable.clearCachedNumber();
                }
            }
        }
    }

    public Formula putFormula(String name,Formula aFormula){
        aFormula.getEvaluatingParameters().getVarsListener().bind(
            (String vname)->{
                if (this.innerAbstractFormulaStorage.containsKey(vname)){
                    return this.innerAbstractFormulaStorage.get(vname).getNumber();
                }
                return null;
            }
        );
        if (this.innerAbstractFormulaStorage.containsKey(name)){
            deleteAbstractFormula(name);
        }
        this.innerAbstractFormulaStorage.put(name, aFormula);
        bindAbstractFormulaDependencies(name,aFormula);
        return aFormula;
    }

    public Formula putFormula(Formula aFormula){
        aFormula.getEvaluatingParameters().getVarsListener().bind(
            (String vname)->{
                if (this.innerAbstractFormulaStorage.containsKey(vname)){
                    return this.innerAbstractFormulaStorage.get(vname).getNumber();
                }
                return null;
            }
        );
        this.noNameFormula.add(aFormula);
        return aFormula;
    }
}
