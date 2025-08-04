package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class no6 extends at7 {
    public static final Pattern D0 = Pattern.compile("(.+?)='(.*?)';", 32);
    public final CharsetDecoder B0;
    public final CharsetDecoder C0;

    public no6() {
        super(17);
        this.B0 = f22.c.newDecoder();
        this.C0 = f22.b.newDecoder();
    }

    @Override // defpackage.at7
    public final a39 m(f39 f39Var, ByteBuffer byteBuffer) {
        String string;
        CharsetDecoder charsetDecoder = this.C0;
        CharsetDecoder charsetDecoder2 = this.B0;
        String str = null;
        try {
            string = charsetDecoder2.decode(byteBuffer).toString();
        } catch (CharacterCodingException unused) {
            try {
                String string2 = charsetDecoder.decode(byteBuffer).toString();
                charsetDecoder.reset();
                byteBuffer.rewind();
                string = string2;
            } catch (CharacterCodingException unused2) {
                charsetDecoder.reset();
                byteBuffer.rewind();
                string = null;
            } catch (Throwable th) {
                charsetDecoder.reset();
                byteBuffer.rewind();
                throw th;
            }
        } finally {
            charsetDecoder2.reset();
            byteBuffer.rewind();
        }
        byte[] bArr = new byte[byteBuffer.limit()];
        byteBuffer.get(bArr);
        if (string == null) {
            return new a39(new ro6(null, null, bArr));
        }
        Matcher matcher = D0.matcher(string);
        String str2 = null;
        for (int iEnd = 0; matcher.find(iEnd); iEnd = matcher.end()) {
            String strGroup = matcher.group(1);
            String strGroup2 = matcher.group(2);
            if (strGroup != null) {
                String strA = fja.A(strGroup);
                strA.getClass();
                if (strA.equals("streamurl")) {
                    str2 = strGroup2;
                } else if (strA.equals("streamtitle")) {
                    str = strGroup2;
                }
            }
        }
        return new a39(new ro6(str, str2, bArr));
    }
}
