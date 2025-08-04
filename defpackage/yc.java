package defpackage;

/* loaded from: classes2.dex */
public final class yc implements tze {
    public final p7c a = new p7c("^[a-zA-ZА-я\\u0401\\u0451\\u00eb\\u00cb\\- ]+$");

    @Override // defpackage.tze
    public final hge a(int i, String str) {
        Integer numD;
        if (str.length() <= 0 || this.a.a(str) || (numD = a24.D(i, m7c.a(yc.class))) == null) {
            return null;
        }
        return new hge(numD.intValue());
    }
}
