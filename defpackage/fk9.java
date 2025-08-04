package defpackage;

/* loaded from: classes2.dex */
public final class fk9 implements tze {
    @Override // defpackage.tze
    public final hge a(int i, String str) {
        if (str.length() <= 0) {
            return null;
        }
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt != '-' && cCharAt != ' ') {
                return null;
            }
        }
        Integer numD = a24.D(i, m7c.a(fk9.class));
        if (numD != null) {
            return new hge(numD.intValue());
        }
        return null;
    }
}
