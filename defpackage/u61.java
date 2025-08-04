package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class u61 implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ u61(Object obj, boolean z, int i) {
        this.a = i;
        this.c = obj;
        this.b = z;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        switch (this.a) {
            case 0:
                j61 j61Var = j61.c;
                long j = ((ug6) ((wg6) this.c)).a;
                d34 d34VarP1 = j61Var.P1();
                StringBuilder sbK = hr1.k(j, ":call-user?opponent_id=", "&video_enabled=");
                sbK.append(this.b);
                sbK.append("&microphone_enabled=true");
                d34VarP1.b(sbK.toString(), null);
                break;
            default:
                hl1.x((hl1) this.c, this.b);
                break;
        }
        return jue.a;
    }
}
