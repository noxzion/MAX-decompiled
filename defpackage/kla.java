package defpackage;

/* loaded from: classes2.dex */
public final /* synthetic */ class kla implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ zla b;
    public final /* synthetic */ String c;

    public /* synthetic */ kla(zla zlaVar, String str, int i) {
        this.a = i;
        this.b = zlaVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                zla zlaVar = this.b;
                zlaVar.getClass();
                StringBuilder sb = new StringBuilder("set sdp error ");
                String str = this.c;
                sb.append(str);
                zlaVar.j(sb.toString(), "set.sdp2");
                zlaVar.N0.log(tqd.callError, "setSdpFailed", (String) null);
                zlaVar.G0.post(new ola(zlaVar, str, 3));
                break;
            case 1:
                zla zlaVar2 = this.b;
                zlaVar2.getClass();
                StringBuilder sb2 = new StringBuilder("create sdp error ");
                String str2 = this.c;
                sb2.append(str2);
                zlaVar2.j(sb2.toString(), "create.sdp2");
                zlaVar2.N0.log(tqd.callError, "onCreateSDPFailed", (String) null);
                zlaVar2.G0.post(new ola(zlaVar2, str2, 1));
                break;
            default:
                zla zlaVar3 = this.b;
                yla ylaVar = zlaVar3.d1;
                if (ylaVar != null) {
                    ylaVar.h(zlaVar3, this.c);
                    break;
                }
                break;
        }
    }
}
