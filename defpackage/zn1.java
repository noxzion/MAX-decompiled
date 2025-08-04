package defpackage;

import ru.ok.android.externcalls.sdk.video.CameraManager;

/* loaded from: classes.dex */
public final /* synthetic */ class zn1 extends gc9 {
    public final /* synthetic */ int a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zn1(int i, int i2, Class cls, Object obj, String str, String str2) {
        super(obj, cls, str, str2, i);
        this.a = i2;
    }

    @Override // defpackage.gc9, defpackage.i77
    public final Object get() {
        switch (this.a) {
            case 0:
                CameraManager cameraManagerA = ((d11) this.receiver).a();
                boolean z = false;
                if (cameraManagerA != null && cameraManagerA.isCameraEnabled()) {
                    z = true;
                }
                break;
        }
        return ((ac9) this.receiver).d;
    }

    @Override // defpackage.gc9, defpackage.e77
    public final void set(Object obj) {
        switch (this.a) {
            case 0:
                d11 d11Var = (d11) this.receiver;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                CameraManager cameraManagerA = d11Var.a();
                if (cameraManagerA != null) {
                    cameraManagerA.setCameraEnabled(zBooleanValue);
                    break;
                }
                break;
            case 1:
                ((ac9) this.receiver).a = (k88) obj;
                break;
            case 2:
                ((ac9) this.receiver).c = (k88) obj;
                break;
            case 3:
                ((ac9) this.receiver).b = (k88) obj;
                break;
            case 4:
                ((ac9) this.receiver).a = (k88) obj;
                break;
            case 5:
                ((ac9) this.receiver).b = (k88) obj;
                break;
            case 6:
                ((ac9) this.receiver).c = (k88) obj;
                break;
            case 7:
                ((ac9) this.receiver).d = (k88) obj;
                break;
            case 8:
                ((ac9) this.receiver).a = (k88) obj;
                break;
            case 9:
                ((ac9) this.receiver).b = (k88) obj;
                break;
            case 10:
                ((ac9) this.receiver).c = (k88) obj;
                break;
            case 11:
                ((ac9) this.receiver).d = (k88) obj;
                break;
            default:
                ((ac9) this.receiver).d = (k88) obj;
                break;
        }
    }
}
