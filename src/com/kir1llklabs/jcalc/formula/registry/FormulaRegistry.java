package com.kir1llklabs.jcalc.formula.registry;

import java.util.ArrayList;
import java.util.HashMap;

import com.kir1llklabs.jcalc.exceptions.formula.FormulaCollisionException;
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

    private void checkFormulaCollisions(CollisionDataSaver collisionDataSaver){
        while (collisionDataSaver.stack.size()>0){
            String name = collisionDataSaver.stack.remove(0);
            if (!hasFormula(name)){
                
                continue;
            }
            AbstractFormula abstractFormula = getFormula(name);
            if (collisionDataSaver.collisionHistory.containsKey(name)){
                FormulaCollisionException formulaCollisionException = new FormulaCollisionException(name);

                FormulaCollisionInfoBuilder formulaCollisionInfoBuilder = new FormulaCollisionInfoBuilder();
                formulaCollisionInfoBuilder.setOriginFormulaName(collisionDataSaver.originFormulaName);

                //восстановление ответа из цикла
                String lastName = name;
                formulaCollisionInfoBuilder.addNode(new FormulaCollisionNode(name));
                while (lastName!=null){
                    
                    if (collisionDataSaver.collisionHistory.containsKey(lastName)){
                        lastName=collisionDataSaver.collisionHistory.get(lastName);
                        formulaCollisionInfoBuilder.addNode(new FormulaCollisionNode(lastName));
                    }
                    else {
                        break;
                    }
                }
                formulaCollisionInfoBuilder.addNode(new FormulaCollisionNode(name));

                formulaCollisionException.setCollisionInfo(formulaCollisionInfoBuilder.build());
                throw formulaCollisionException;
            }
            HashMap<String,Integer> varsMap =abstractFormula.getInnerVars();
            for (String n:varsMap.keySet()){
                collisionDataSaver.collisionHistory.put(n, name);
                collisionDataSaver.stack.add(n);
            }
        }
    }

    private void checkFormulaCollisions(String name,Formula formula){
        CollisionDataSaver collisionDataSaver = new CollisionDataSaver();
        collisionDataSaver.originFormulaName=name;
        this.innerAbstractFormulaStorage.put(name, formula);
        collisionDataSaver.stack.add(name);
        checkFormulaCollisions(collisionDataSaver);
    }

    public Formula putFormula(String name,Formula aFormula){
        if (this.innerAbstractFormulaStorage.containsKey(name)){
            deleteAbstractFormula(name);
        }
        this.innerAbstractFormulaStorage.put(name, aFormula);
        try {
            checkFormulaCollisions(name, aFormula);
        }catch (RuntimeException exception){
            deleteAbstractFormula(name);
            throw exception;
        }
        aFormula.getEvaluatingParameters().getVarsListener().bind(
            (String vname)->{
                if (this.innerAbstractFormulaStorage.containsKey(vname)){
                    return this.innerAbstractFormulaStorage.get(vname).getNumber();
                }
                return null;
            }
        );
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
