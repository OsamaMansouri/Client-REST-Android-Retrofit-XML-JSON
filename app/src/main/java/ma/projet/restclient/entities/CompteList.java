package ma.projet.restclient.entities;

import org.simpleframework.xml.ElementList;
import org.simpleframework.xml.Root;
import java.util.List;

/**
 * Wrapper class for XML list responses.
 * 
 * This class is necessary because XML requires a root element to contain a list.
 * When the server returns XML, it wraps the list of accounts in a root element.
 * 
 * The @ElementList annotation with inline=true means the items appear directly
 * under the root element without an additional container tag.
 * 
 * Example XML structure:
 * <List>
 *   <item>...</item>
 *   <item>...</item>
 * </List>
 * 
 * @author Educational Project
 * @version 1.0
 */
@Root(name = "List", strict = false)
public class CompteList {
    /**
     * List of accounts. The inline=true attribute means items appear directly
     * under the root without a wrapper tag.
     */
    @ElementList(inline = true, entry = "item")
    private List<Compte> comptes;

    public List<Compte> getComptes() {
        return comptes;
    }

    public void setComptes(List<Compte> comptes) {
        this.comptes = comptes;
    }
}