package defpackage;

/* loaded from: classes.dex */
public final class uu2 implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ sg9 b;

    public /* synthetic */ uu2(sg9 sg9Var, int i) {
        this.a = i;
        this.b = sg9Var;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        switch (this.a) {
            case 0:
                qo3 qo3Var = qo3.c;
                apd apdVar = (apd) this.b;
                qo3Var.Z1(apdVar.b, apdVar.c);
                break;
            case 1:
                kdb kdbVar = kdb.c;
                udb udbVar = (udb) this.b;
                long j = udbVar.b;
                kdbVar.P1().b(":call-user?opponent_id=" + j + "&video_enabled=" + udbVar.d, null);
                break;
            case 2:
                kdb.c.P1().b(":call-join-link?link=".concat(((udb) this.b).e), null);
                break;
            default:
                kdb kdbVar2 = kdb.c;
                udb udbVar2 = (udb) this.b;
                long j2 = udbVar2.b;
                kdbVar2.P1().b(":call-chat?chat_id=" + j2 + "&video_enabled=" + udbVar2.d, null);
                break;
        }
        return jue.a;
    }
}
