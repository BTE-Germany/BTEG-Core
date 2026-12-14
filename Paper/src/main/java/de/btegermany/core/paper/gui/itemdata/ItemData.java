package de.btegermany.core.paper.gui.itemdata;

import de.btegermany.core.paper.item.TranslatableItem;
import de.btegermany.core.paper.item.head.CustomHead;

public interface ItemData {

    TranslatableItem getItem(CustomHead defaultHead);

}
