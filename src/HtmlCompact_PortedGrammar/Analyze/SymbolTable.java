package HtmlCompact_PortedGrammar.Analyze;

import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

public class SymbolTable {
    private Stack<Map<String, Symbol>> scopes = new Stack<>();
    private int currentScopeLevel = 0;

    public SymbolTable() {
        // Global scope
        scopes.push(new HashMap<>());
    }

    public void enterScope() {
        currentScopeLevel++;
        scopes.push(new HashMap<>());
    }

    public void exitScope() {
        if (!scopes.isEmpty()) {
            scopes.pop();
            currentScopeLevel--;
        }
    }

    public int getCurrentScopeLevel() {
        return currentScopeLevel;
    }

    public boolean insert(Symbol symbol) {
        Map<String, Symbol> currentScope = scopes.peek();
        if (currentScope.containsKey(symbol.getName())) {
            return false;
        }
        currentScope.put(symbol.getName(), symbol);
        return true;
    }
    
    public Symbol lookup(String name) {
        for (int i = scopes.size() - 1; i >= 0; i--) {
            if (scopes.get(i).containsKey(name)) {
                return scopes.get(i).get(name);
            }
        }
        return null;
    }

    public Symbol lookupCurrentScope(String name) {
        if (scopes.isEmpty()) return null;
        return scopes.peek().get(name);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("--- Symbol Table ---\n");
        for (int i = 0; i < scopes.size(); i++) {
            sb.append("Scope Level: ").append(i).append("\n");
            Map<String, Symbol> scope = scopes.get(i);
            if (scope.isEmpty()) {
                sb.append("  <empty>\n");
            } else {
                for (Symbol symbol : scope.values()) {
                    sb.append("  - ").append(symbol).append("\n");
                }
            }
        }
        sb.append("--------------------\n");
        return sb.toString();
    }
}
