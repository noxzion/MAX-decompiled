package defpackage;

import scout.Component;

/* loaded from: classes2.dex */
public abstract class uo extends Component {
    /* JADX WARN: Illegal instructions before constructor call */
    public uo() {
        hnc hncVar = at7.w0;
        if (hncVar == null) {
            throw new IllegalArgumentException("Trying to access DI graph before initialization!".toString());
        }
        super(hncVar);
    }
}
