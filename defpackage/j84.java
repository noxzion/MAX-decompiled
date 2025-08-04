package defpackage;

import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class j84 extends uw5 {
    public final /* synthetic */ int B0;
    public final Map C0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j84(int i, Map map) {
        super(10);
        this.B0 = i;
        this.C0 = map;
    }

    @Override // defpackage.uw5
    public final Map Z() {
        switch (this.B0) {
        }
        return this.C0;
    }

    @Override // defpackage.uw5, java.util.Map
    public final boolean containsKey(Object obj) {
        switch (this.B0) {
            case 0:
                if (obj == null || !super.containsKey(obj)) {
                }
                break;
            default:
                if (obj == null || !super.containsKey(obj)) {
                }
                break;
        }
        return false;
    }

    @Override // defpackage.uw5, java.util.Map
    public final Set entrySet() {
        switch (this.B0) {
            case 0:
                return gp0.j(super.entrySet(), new i84(2));
            default:
                return gp0.j(super.entrySet(), new i84(1));
        }
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        switch (this.B0) {
            case 0:
                if (obj == null || !ct0.j(this, obj)) {
                }
                break;
            default:
                if (obj == null || !ct0.j(this, obj)) {
                }
                break;
        }
        return false;
    }

    @Override // defpackage.uw5, java.util.Map
    public final Object get(Object obj) {
        switch (this.B0) {
            case 0:
                if (obj != null) {
                    break;
                }
                break;
            default:
                if (obj != null) {
                    break;
                }
                break;
        }
        return (List) super.get(obj);
    }

    @Override // java.util.Map
    public final int hashCode() {
        switch (this.B0) {
        }
        return gp0.v(entrySet());
    }

    @Override // defpackage.uw5, java.util.Map
    public final boolean isEmpty() {
        switch (this.B0) {
            case 0:
                if (!super.isEmpty()) {
                    if (super.size() != 1 || !super.containsKey(null)) {
                    }
                }
                break;
            default:
                if (!super.isEmpty()) {
                    if (super.size() != 1 || !super.containsKey(null)) {
                    }
                }
                break;
        }
        return true;
    }

    @Override // defpackage.uw5, java.util.Map
    public final Set keySet() {
        switch (this.B0) {
            case 0:
                return gp0.j(super.keySet(), new i84(0));
            default:
                return gp0.j(super.keySet(), new i84(3));
        }
    }

    @Override // defpackage.at7
    public final Object n() {
        switch (this.B0) {
        }
        return this.C0;
    }

    @Override // defpackage.uw5, java.util.Map
    public final int size() {
        switch (this.B0) {
            case 0:
                return super.size() - (super.containsKey(null) ? 1 : 0);
            default:
                return super.size() - (super.containsKey(null) ? 1 : 0);
        }
    }
}
