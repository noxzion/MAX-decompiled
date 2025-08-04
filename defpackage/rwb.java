package defpackage;

import one.me.rlottie.RLottieDrawable;

/* loaded from: classes2.dex */
public final class rwb implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ RLottieDrawable b;

    public /* synthetic */ rwb(RLottieDrawable rLottieDrawable, int i) {
        this.a = i;
        this.b = rLottieDrawable;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0139 A[Catch: Exception -> 0x0106, TryCatch #4 {Exception -> 0x0106, blocks: (B:33:0x00b6, B:37:0x00c1, B:39:0x00cb, B:58:0x0125, B:60:0x012d, B:62:0x0133, B:64:0x0139, B:65:0x0142, B:67:0x0148, B:69:0x014e, B:70:0x0177, B:73:0x019b, B:75:0x01b3, B:76:0x01b8, B:78:0x01c4, B:80:0x01c8, B:82:0x01cc, B:84:0x01cf, B:85:0x01d5, B:86:0x01de, B:88:0x01e1, B:89:0x01e7, B:91:0x01f2, B:93:0x01f6, B:95:0x01fa, B:97:0x01fd, B:98:0x0203, B:99:0x020c, B:101:0x020f, B:102:0x0215, B:103:0x021e, B:108:0x022a, B:110:0x022e, B:111:0x0238, B:112:0x023d, B:114:0x0241, B:116:0x024b, B:117:0x024f, B:119:0x0253, B:121:0x0259, B:123:0x0268, B:124:0x026d, B:106:0x0224, B:54:0x00fe, B:57:0x0109), top: B:169:0x00b6 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0148 A[Catch: Exception -> 0x0106, TryCatch #4 {Exception -> 0x0106, blocks: (B:33:0x00b6, B:37:0x00c1, B:39:0x00cb, B:58:0x0125, B:60:0x012d, B:62:0x0133, B:64:0x0139, B:65:0x0142, B:67:0x0148, B:69:0x014e, B:70:0x0177, B:73:0x019b, B:75:0x01b3, B:76:0x01b8, B:78:0x01c4, B:80:0x01c8, B:82:0x01cc, B:84:0x01cf, B:85:0x01d5, B:86:0x01de, B:88:0x01e1, B:89:0x01e7, B:91:0x01f2, B:93:0x01f6, B:95:0x01fa, B:97:0x01fd, B:98:0x0203, B:99:0x020c, B:101:0x020f, B:102:0x0215, B:103:0x021e, B:108:0x022a, B:110:0x022e, B:111:0x0238, B:112:0x023d, B:114:0x0241, B:116:0x024b, B:117:0x024f, B:119:0x0253, B:121:0x0259, B:123:0x0268, B:124:0x026d, B:106:0x0224, B:54:0x00fe, B:57:0x0109), top: B:169:0x00b6 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x019b A[Catch: Exception -> 0x0106, TryCatch #4 {Exception -> 0x0106, blocks: (B:33:0x00b6, B:37:0x00c1, B:39:0x00cb, B:58:0x0125, B:60:0x012d, B:62:0x0133, B:64:0x0139, B:65:0x0142, B:67:0x0148, B:69:0x014e, B:70:0x0177, B:73:0x019b, B:75:0x01b3, B:76:0x01b8, B:78:0x01c4, B:80:0x01c8, B:82:0x01cc, B:84:0x01cf, B:85:0x01d5, B:86:0x01de, B:88:0x01e1, B:89:0x01e7, B:91:0x01f2, B:93:0x01f6, B:95:0x01fa, B:97:0x01fd, B:98:0x0203, B:99:0x020c, B:101:0x020f, B:102:0x0215, B:103:0x021e, B:108:0x022a, B:110:0x022e, B:111:0x0238, B:112:0x023d, B:114:0x0241, B:116:0x024b, B:117:0x024f, B:119:0x0253, B:121:0x0259, B:123:0x0268, B:124:0x026d, B:106:0x0224, B:54:0x00fe, B:57:0x0109), top: B:169:0x00b6 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01b8 A[Catch: Exception -> 0x0106, TryCatch #4 {Exception -> 0x0106, blocks: (B:33:0x00b6, B:37:0x00c1, B:39:0x00cb, B:58:0x0125, B:60:0x012d, B:62:0x0133, B:64:0x0139, B:65:0x0142, B:67:0x0148, B:69:0x014e, B:70:0x0177, B:73:0x019b, B:75:0x01b3, B:76:0x01b8, B:78:0x01c4, B:80:0x01c8, B:82:0x01cc, B:84:0x01cf, B:85:0x01d5, B:86:0x01de, B:88:0x01e1, B:89:0x01e7, B:91:0x01f2, B:93:0x01f6, B:95:0x01fa, B:97:0x01fd, B:98:0x0203, B:99:0x020c, B:101:0x020f, B:102:0x0215, B:103:0x021e, B:108:0x022a, B:110:0x022e, B:111:0x0238, B:112:0x023d, B:114:0x0241, B:116:0x024b, B:117:0x024f, B:119:0x0253, B:121:0x0259, B:123:0x0268, B:124:0x026d, B:106:0x0224, B:54:0x00fe, B:57:0x0109), top: B:169:0x00b6 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() throws java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 796
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rwb.run():void");
    }
}
