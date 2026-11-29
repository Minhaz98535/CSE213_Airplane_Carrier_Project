package NonUser;

import java.io.Serializable;

public class InventoryItem implements Serializable {
    protected String name, toolId, type, status;
    protected int quantity, scarceLimit, surplusLimit;

    public InventoryItem(String name, String toolId, String type, int quantity, int scarceLimit, int surplusLimit) {
        this.name = name;
        this.toolId = toolId;
        this.type = type;
        this.quantity = quantity;
        this.scarceLimit = scarceLimit;
        this.surplusLimit = surplusLimit;
        this.status = setStatus();
    }

    public String getName() {
        return name;
    }

    public String getToolId() {
        return toolId;
    }

    public String getType() {
        return type;
    }

    public String getStatus() {
        return status;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getScarceLimit() {
        return scarceLimit;
    }

    public int getSurplusLimit() {
        return surplusLimit;
    }

    public void setType(String type) {
        this.type = type;
    }
    public String setStatus() {
        if(quantity < scarceLimit){
            return "Scarce";
        }
        else if(quantity > surplusLimit){
            return "Surplus";
        }
        else{
            return "Sufficient";
        }
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setScarceLimit(int scarceLimit) {
        this.scarceLimit = scarceLimit;
    }

    public void setSurplusLimit(int surplusLimit) {
        this.surplusLimit = surplusLimit;
    }

    @Override
    public String toString() {
        return "InventoryItem{" +
                "name='" + name + '\'' +
                ", toolId='" + toolId + '\'' +
                ", type='" + type + '\'' +
                ", status='" + status + '\'' +
                ", quantity=" + quantity +
                ", scarceLimit=" + scarceLimit +
                ", surplusLimit=" + surplusLimit +
                '}';
    }
}
