package defpackage;

import android.content.Context;
import ru.ok.tamtam.android.prefs.PmsKey;

/* loaded from: classes2.dex */
public abstract class sqc extends f3 {
    public final vqc h;

    public sqc(Context context, we5 we5Var, vqc vqcVar) {
        super(context, "features_prefs", we5Var);
        this.h = vqcVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [f3] */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    public final boolean m(PmsKey pmsKey, boolean z) {
        Boolean boolValueOf;
        Object objValueOf = Boolean.valueOf(z);
        boolean zContains = this.g.contains(pmsKey.name());
        ?? r4 = this;
        if (!zContains) {
            r4 = this.h;
        }
        xy2 xy2VarA = m7c.a(Boolean.class);
        if (xy2VarA.equals(m7c.a(Boolean.TYPE))) {
            boolValueOf = Boolean.valueOf(r4.c(pmsKey.name(), z));
        } else if (xy2VarA.equals(m7c.a(Long.TYPE))) {
            boolValueOf = (Boolean) Long.valueOf(r4.g.getLong(pmsKey.name(), ((Long) objValueOf).longValue()));
        } else {
            if (!xy2VarA.equals(m7c.a(String.class))) {
                throw new IllegalArgumentException("Unsupported type: " + m7c.a(Boolean.class));
            }
            Object string = r4.g.getString(pmsKey.name(), (String) objValueOf);
            if (string == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
            boolValueOf = (Boolean) string;
        }
        return boolValueOf.booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [f3] */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    public final long n(PmsKey pmsKey) {
        Long lValueOf;
        boolean zContains = this.g.contains(pmsKey.name());
        ?? r6 = this;
        if (!zContains) {
            r6 = this.h;
        }
        xy2 xy2VarA = m7c.a(Long.class);
        if (xy2VarA.equals(m7c.a(Boolean.TYPE))) {
            lValueOf = (Long) Boolean.valueOf(r6.c(pmsKey.name(), ((Boolean) 0L).booleanValue()));
        } else if (xy2VarA.equals(m7c.a(Long.TYPE))) {
            lValueOf = Long.valueOf(r6.g.getLong(pmsKey.name(), 0L));
        } else {
            if (!xy2VarA.equals(m7c.a(String.class))) {
                throw new IllegalArgumentException("Unsupported type: " + m7c.a(Long.class));
            }
            Object string = r6.g.getString(pmsKey.name(), (String) 0L);
            if (string == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
            }
            lValueOf = (Long) string;
        }
        return lValueOf.longValue();
    }
}
