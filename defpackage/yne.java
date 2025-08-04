package defpackage;

/* loaded from: classes2.dex */
public final class yne extends b97 implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ zne b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yne(zne zneVar, int i) {
        super(0);
        this.a = i;
        this.b = zneVar;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        String strVersionName;
        switch (this.a) {
            case 0:
                zne zneVar = this.b;
                String str = zneVar.a;
                boe boeVarA = zneVar.a();
                if (boeVarA == null || (strVersionName = boeVarA.versionName()) == null) {
                    strVersionName = "NA";
                }
                boe boeVarA2 = zneVar.a();
                String strBuildUuid = boeVarA2 != null ? boeVarA2.buildUuid() : null;
                boe boeVarA3 = zneVar.a();
                return new vne(str, strVersionName, strBuildUuid, boeVarA3 != null ? boeVarA3.environment() : null);
            default:
                zne zneVar2 = this.b;
                try {
                    return at7.G(zneVar2.a);
                } catch (Exception unused) {
                    String str2 = zneVar2.a;
                    return null;
                }
        }
    }
}
