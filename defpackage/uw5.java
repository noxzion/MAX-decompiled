package defpackage;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class uw5 extends at7 implements Map {
    public abstract Map Z();

    public final boolean a0(Object obj) {
        hu7 hu7Var = new hu7(entrySet().iterator());
        if (obj == null) {
            while (hu7Var.hasNext()) {
                if (hu7Var.next() == null) {
                    return true;
                }
            }
        } else {
            while (hu7Var.hasNext()) {
                if (obj.equals(hu7Var.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // java.util.Map
    public final void clear() {
        Z().clear();
    }

    public boolean containsKey(Object obj) {
        return Z().containsKey(obj);
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return a0(obj);
    }

    public Set entrySet() {
        return Z().entrySet();
    }

    public Object get(Object obj) {
        return Z().get(obj);
    }

    public boolean isEmpty() {
        return Z().isEmpty();
    }

    public Set keySet() {
        return Z().keySet();
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        return Z().put(obj, obj2);
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        Z().putAll(map);
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        return Z().remove(obj);
    }

    public int size() {
        return Z().size();
    }

    @Override // java.util.Map
    public final Collection values() {
        return Z().values();
    }
}
