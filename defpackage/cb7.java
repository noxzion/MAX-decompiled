package defpackage;

/* loaded from: classes2.dex */
public final class cb7 implements tze {
    @Override // defpackage.tze
    public final hge a(int i, String str) {
        Integer numD;
        if (str.length() < 60 || (numD = a24.D(i, m7c.a(cb7.class))) == null) {
            return null;
        }
        return new hge(numD.intValue());
    }
}
