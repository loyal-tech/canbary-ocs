//package com.adopt.OCS.aaa.eap.util;
//
//import com.adopt.OCS.aaa.util.RadiusUtil;
//
//import javax.xml.bind.DatatypeConverter;
//import java.io.IOException;
//import java.security.*;
//import java.security.cert.Certificate;
//import java.security.cert.CertificateEncodingException;
//import java.security.cert.X509Certificate;
//import java.security.spec.InvalidKeySpecException;
//import java.util.Optional;
//
//public class RSAPSSSignature {
//
//    public static byte[] sign(PrivateKey privateKey, byte[] message) throws NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException, SignatureException {
//
//        // Create a Signature object with RSA-PSS algorithm
//        Signature signature = Signature.getInstance("SHA256withRSA"); //"RSASSA-PSS" // in case of 0401 we have to use above algorithm "SHA256withRSA" and have to provide data without any hashing applied to message bytes without
//
//        // Initialize Signature with private key
//        signature.initSign(privateKey);
//
//        // Hash the message with SHA-256
//     //  MessageDigest sha256 = MessageDigest.getInstance("SHA-256");
//      // byte[] hash = sha256.digest(message);
//
//        // Set up PSS parameters
//      //  PSSParameterSpec pssSpec = new PSSParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, 32, 1);
//
//        // Update Signature with the hashed message
//       // signature.setParameter(pssSpec);
//        signature.update(message);
//
//        // Generate the signature
//        byte[] signatureBytes = signature.sign();
//
//        System.out.println("Signature string: " + RadiusUtil.getHexString(signatureBytes));
//        System.out.println("Signature length: " + signatureBytes.length);
//
//        return signatureBytes;
//    }
//
//    public static boolean isVerified(PublicKey publicKey, byte[] message, byte[] signature) throws NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException, SignatureException {
//
//        Signature verifier = Signature.getInstance("SHA256withRSA"); //RSASSA-PSS
//        verifier.initVerify(publicKey);
//        verifier.update(message);
//
//        boolean isVerified = verifier.verify(signature);
//        System.out.println("Signature verified: "+isVerified);
//
//        return isVerified;
//    }
//
//    public static void main(String[] args) throws InvalidAlgorithmParameterException, NoSuchAlgorithmException, SignatureException, InvalidKeyException, CertificateEncodingException, IOException, InvalidKeySpecException, NoSuchProviderException {
//        Optional<Certificate> certificate = CertificateUtil.parseCertificate("/home/adopt/Documents/certificate/client.crt");
//        X509Certificate certificate1 = (X509Certificate) certificate.get();
//        PublicKey publicKey = certificate1.getPublicKey();
//
//        PrivateKey privateKey = CertificateUtil.readPrivateKey("/home/adopt/Documents/certificate/client.key");
//
//
//        byte[] messageBytes = DatatypeConverter.parseHexBinary("16030100b3010000af030361b453010b95672b289381a2cd03cbf5c227008bd1ce4cca9e0fd826b0176118000038c02cc030009fcca9cca8ccaac02bc02f009ec024c028006bc023c0270067c00ac0140039c009c0130033009d009c003d003c0035002f00ff0100004e000b000403000102000a000c000a001d0017001e001900180016000000170000000d002a0028040305030603080708080809080a080b080408050806040105010601030303010302040205020602160303003d0200003903034f0d71b89528dc7e6fd79c2d2170e297ebf7d6bafc45c4e02d0a9150926a630700c030000011ff01000100000b0004030001020017000016030307910b00078d00078a0003933082038f3082027702144461573fd687fd7aea2cdda75c4445219532a96a300d06092a864886f70d01010b0500308185310b300906035504061302494e310b300906035504080c02474a3112301006035504070c0941686d656461626164310e300c060355040a0c0541646f707431143012060355040b0c0b446576656c6f706d656e74310f300d06035504030c06736f6e697961311e301c06092a864886f70d010901160f61646f707440676d61696c2e636f6d301e170d3234303430383035353831395a170d3235303430383035353831395a308181310b300906035504061302494e3110300e06035504080c0747756a617261743110300e06035504070c074d656873616e61310d300b060355040a0c044946434f3111300f060355040b0c084669616e616e6365310c300a06035504030c0352616d311e301c06092a864886f70d010901160f696666636f40676d61696c2e636f6d30820122300d06092a864886f70d01010105000382010f003082010a0282010100f364667cc9c5c6817b20c43ea25e5211f3a19a25d68ccfcf563c0f040eb17757d0eebaf77d36841993bcb775627c5c524663ca25c958d0b3a09ebea07fc66fa04cd1750783540c08051f31407e7827fd60858870e9a8feba8b9a9709a31cf5a20cbd64319217c9551615ab87524e80fa7517c85086c5b1c4dc526848e4f88db7b7977d96ed6de2ef454754bf0cb5abea4c22da91789c2c47882d5dad3a01df5bc824739938f3bffb6a45a3b8c261bfa6960044524a81430ebd89f542afaa2b47ebbabc1ea8c18fb236897e104e0c7a3221a14fab1295796be64bc9deaef741477bb4cd5788dc8fa7a429f6a9927100661743756e121c7f2c9264cf4d7571d3690203010001300d06092a864886f70d01010b050003820101004938158e58e342e083fbafb0a4c0838f1842e600a569e4629f3f3b66cea9107a7d48f283b461976a0084098f6bcbb55a36e6162cb5eeed3206e6be4b6b248676a999799a9cc20b0d9917bad9f13da0f11f174224587db72bb3c68ef6c74f293f816ac84d24c5feed8a384827f0a56d3680a4c291dd92da550584f5051871d92a3160e9aa79b216dd502f15c0607cca4832c498f1b21d9ead8cac90cf3b45950e16f4fb46e23a65015c83bed028f9b3a0c8c65cd0cc16497a7a5da8e2cbb880dcd3be1479b35f7aa5eda584b843400a782b07af9bd0b4e6322f685920fb0a40f1ee42c73cd129bcb564dd313f9128a01d215fa597b1dbc7c7988a7ba1e6bcc6c80003f1308203ed308202d5a003020102021401d87be58cf138e5dc67843fee8a4572ff08110c300d06092a864886f70d01010b0500308185310b300906035504061302494e310b300906035504080c02474a3112301006035504070c0941686d656461626164310e300c060355040a0c0541646f707431143012060355040b0c0b446576656c6f706d656e74310f300d06035504030c06736f6e697961311e301c06092a864886f70d010901160f61646f707440676d61696c2e636f6d301e170d3234303430383035353435365a170d3235303430383035353435365a308185310b300906035504061302494e310b300906035504080c02474a3112301006035504070c0941686d656461626164310e300c060355040a0c0541646f707431143012060355040b0c0b446576656c6f706d656e74310f300d06035504030c06736f6e697961311e301c06092a864886f70d010901160f61646f707440676d61696c2e636f6d30820122300d06092a864886f70d01010105000382010f003082010a02820101008ac5988680870d83c14faf8b5c6f666fc965dcbd526fc0b90a8b9a0a0fe7449fab112863767206fefd7083b9d92ef57337b44b86905aca943dac6eaab1d0156181a3785f083bedef3790cb66a0a866e4e13a37bf54c1ffc3ae894f330b72d1ab72f6d20717a019d107bb9e8152944a5295b29ddd7a7f45d1c0f66a2b8ab7d75f647b77d619283ed2f8f1bc80a71a4eaa0bc66db20f07899dbae14a5c6d6b47b04bd4532159e717dc27de98b7c5f3f89fe327746922449333295479e73f65a961e470536be2bf0632463a75fbd875f7f7b03f02f9ed5288557aa6d2d371731cf6331f620112c6797b4dc1069c9c4c2c3a84c01c8364e16587f622b3ba8fc655f10203010001a3533051301d0603551d0e04160414cbb927007145456811520b867c058c61da6bb563301f0603551d23041830168014cbb927007145456811520b867c058c61da6bb563300f0603551d130101ff040530030101ff300d06092a864886f70d01010b0500038201010053c5c3116ad25ca9e12ebf76752ed979bba766001f9567fd4afd01734810da23ddabf62948b26219b2c456ce3616d5ea3d40f2cf974bed8e2852fe49aa5fef906ed8185567e99b8f7660b166dd3473062ba92a2e3baf94f0686fa09565f70f8ac9d400b06b712e2eee81ea2d29159d08b992b2564b3e897db2e5a3d600259519cf8757f139be611a8a88e1dc29dc9390a550fba5da2e769d5666de04a5caa8227eb2a88f1475cb12bbd718543f9fc6c143ff76a89b692b54cb3daba9dd673f0beb075ffb13e80713820c60811e63426bd5de2876ad93a8461d80b783a0266de3a2186ce4dc14448d3ea979fa0b550d14d06207010f3ede31cbd97e25adf7ca42160303012c0c00012803001d20af6bf0411e04300168a2a52cf4519faae4c0dac8dd4d3c7490c3b22675c3ef770401010000c121df7fff83966f1d2520c177d5aa9fb40d2c308c82c990c6a8ed77b8798ce5a3a187077ca79794c880cbe9cfa75c0f8fd648e3803a6d7a54b95c3ba3cdae0fd484e5fd0d60960a12281c74d2680be60de41cfd66ca3985cf09cbdf4e72372adab764c7006ca611df8759c0e1cd90e447405ca1c33e97939f66f88f3bf0262ede784696e9a2cacbaeb7d6fcfa096e525078eda2c99317800f58968bf4af838ebcc4a9c5a6934ab224b28b6f9f4cb5b5c4390003fd1d6e5a2d5c1298abe281097e0a076fb4609a76dffcf013463050972ec6160f84a38a9b65a7719d323869d2e6f2e9c704b7aebba37dcf580d284ddfa92b31b2588ca935206b6e94b9cf5716030300be0d0000ba030102400028040305030603080708080809080a080b040108040805080605010601030303010302040205020602008a0088308185310b300906035504061302494e310b300906035504080c02474a3112301006035504070c0941686d656461626164310e300c060355040a0c0541646f707431143012060355040b0c0b446576656c6f706d656e74310f300d06035504030c06736f6e697961311e301c06092a864886f70d010901160f61646f707440676d61696c2e636f6d16030300040e000000");
//
//        //   byte[] signatureBytes = DatatypeConverter.parseHexBinary("ee3f52ec83a24b9f789dc18d1e818053642a9c5ded1704e254e9bc282854268278f229d2458e1817ca379d16db773934990dbb6f76bf1f264a460deec6d031cdf626deaf19f7b131899cf386b3f203632a04075cf8f4c1990599c7c01ac9b788175566902ff7371027e694c8515a8b75f945476ef9bd6b550309b747cad11bb509912f6ef02208d5e1610ada07670134609710f514e091e4d25d0fc86bb65a3ed240bdd7d6cb5bf92024ec4fc61e460bf455d07195009bfa5c295aaff3357aa9d9ab1ac564bb4f810213302bca185fdc418aff8a486d8ace40227cb46320a461fa6c192e335562f2589d0bfc0b1bb8bf2de9ad007f440a20c038f7a023aa352d");
//
//        byte[] signature = DatatypeConverter.parseHexBinary("1b3c3a3063ccaf4b2a5b6512c587fa943cb81686ab1bd5658fea4de9ad0457803c04f6d430d5419b707f8f16092158a6891ec309b3e8555768142c6111482423333d47772036e8c2c715777abc0ead7545cfe89b38b777c3cb2bf3e020393d2a10b9c17d0be8175d25f06f57fbe73d1a2d73b4fd4c549cfe945a4db287ae4dbe3f43e892057eb9691b32aa46c4fdec80c0034c6df3a39bcdfa01d3d9112f35913da88111ad6bab4805cdd29d037c4c05955f453e9ffd68ebe3d317bb9c91a3e256d121bd51f21353febf1c039db582894cb54e9816e45a4edfb84093028b673fb9e1f99524aa5f0c03b97127094a896d828cf2f94f2eefb3b8a6d74dae896c75");
//
//     byte[] signatureBytes = RSAPSSSignature.sign(privateKey, messageBytes);
//        RSAPSSSignature.isVerified(publicKey,messageBytes, signature);
//        boolean verified = RSAPSSSignature.isVerified(publicKey, messageBytes, signature);
//
//        System.out.println("Is verified: " + verified);
//
//
//       /* SM2Signer signer = new SM2Signer();*/
//       /* signer.init(true, privateKey.get);*/
//       /* byte[] message = "Hello, world!".getBytes();*/
//       /* signer.update(message, 0, message.length);*/
//       /* byte[] signature = signer.generateSignature();*/
//
//       /* // Verify signature*/
//       /* signer.init(false, publicKey);*/
//       /* signer.update(message, 0, message.length);*/
//       /* boolean isSignatureValid = signer.verifySignature(signature);*/
//       /* System.out.println("Signature valid: " + isSignatureValid);*/
//
//
//    }
//}
//
