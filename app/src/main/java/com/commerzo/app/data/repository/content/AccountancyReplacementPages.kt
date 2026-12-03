package com.commerzo.app.data.repository.content

/**
 * Clean transcription of the three supplied replacement pages.
 * These pages override damaged/missing source pages by their printed page labels.
 * Publisher branding has been removed. Page 23 Q14's second alternative is visibly cut off.
 */
object AccountancyReplacementPages {
    data class ReplacementPage(val printedPage: Int, val title: String, val content: String, val reviewNote: String = "")

    val pages = listOf(
        ReplacementPage(
            printedPage = 23,
            title = "Model Question Paper 2027 — Set IV",
            content = """Q.9. Write any two conditions of dissolution on contingency of a firm. (2 marks)
OR Which accounts are opened on the dissolution of a firm?

Q.10. A limited company issued 80,000 equity shares of ₹50 each to the public. The whole amount was received on application. Pass the necessary journal entries. (2 marks)
OR What is meant by calls in advance?

Q.11. Clarify the meaning of Calls in Arrears. (2 marks)
OR What is minimum subscription?

Q.12. Write the meaning of Secured Debenture. (2 marks)
OR X Limited purchased a business for ₹4,40,000. The purchase price was paid by 6% debentures of ₹4,00,000 issued at 10% premium. Pass the necessary journal entries in the books of X Ltd.

Q.13. What do you understand by long-term loans? (2 marks)
OR Explain any two objects of financial statements of a company.

Q.14. Calculate Current Ratio from the following: Bank overdraft ₹20,000; Cash ₹15,000; Outstanding expenses ₹10,000; Accrued income ₹5,000; Stock ₹5,000; Prepaid expenses ₹5,000.

Alternative Q.14 begins: Trade payables ₹40,000. Remaining data is cut off in the supplied image.""",
            reviewNote = "The second alternative of Q.14 is incomplete in the supplied scan; do not reconstruct missing figures."
        ),
        ReplacementPage(
            printedPage = 35,
            title = "Accounting for Partnership: Basic Concepts",
            content = """Interest on Capital — visible solution

Partner A:
Initial capital interest = ₹15,000 × 6/100 = ₹900
Additional capital interest = ₹5,000 × 6/100 × 6/12 = ₹150
Total interest on capital = ₹1,050

Partner B:
Initial capital interest = ₹10,000 × 6/100 = ₹600
Additional capital interest = ₹10,000 × 6/100 × 4/12 = ₹200
Total interest on capital = ₹800

Q.5. Akshay, Bhanu and Chakresh established a partnership firm on 01 April 2016 by investing ₹5,00,000, ₹4,00,000 and ₹3,00,000 as capital. Other information:
1. Profit-sharing ratio = 3:2:1.
2. Interest at 6% p.a. is payable on capital.
3. Akshay is to be paid yearly salary of ₹1,20,000.
4. Bhanu is to get yearly commission of ₹50,000.
5. Drawings: Akshay ₹60,000; Bhanu ₹40,000; Chakresh ₹20,000.
6. Interest on drawings: Akshay ₹2,700; Bhanu ₹1,800; Chakresh ₹900.
Net profit for the year ended 31 March 2017 = ₹3,56,600. Prepare Profit and Loss Appropriation Account.

Visible appropriation entries:
Debit: Interest on capital — Akshay ₹30,000; Bhanu ₹24,000; Chakresh ₹18,000 (total ₹72,000); Salary to Akshay ₹1,20,000; Commission to Bhanu ₹50,000.
Credit: Net Profit b/d ₹3,56,600; Interest on drawings — Akshay ₹2,700; Bhanu ₹1,800; Chakresh ₹900 (total ₹5,400).""",
            reviewNote = "The top of the preceding question is cropped in the scan. The visible figures and working are transcribed; missing question wording is not guessed."
        ),
        ReplacementPage(
            printedPage = 110,
            title = "Company Accounts — Numerical Questions",
            content = """Q.1. A limited company issued 80,000 equity shares of ₹50 each to the public. The whole amount was received on applications. Pass the necessary journal entries.

In the books of the company — Journal Entries:
1. Bank A/c Dr. ₹40,00,000
   To Equity Shareholders A/c ₹40,00,000
   (Being application money received)

2. Equity Shareholders A/c Dr. ₹40,00,000
   To Equity Share Capital A/c ₹40,00,000
   (Being application money due)

Q.2. Y Ltd. issued 20,000 equity shares of ₹10 each. All the money was received in lump sum. Give necessary journal entries.

Journal Entries:
1. Bank A/c Dr. ₹2,00,000
   To Equity Shareholders A/c ₹2,00,000
   (Being application money received)

2. Equity Shareholders A/c Dr. ₹2,00,000
   To Equity Share Capital A/c ₹2,00,000
   (Being application money due)

Optional method shown in source:
Bank A/c Dr. ₹2,00,000
   To Equity Share Application and Allotment A/c ₹2,00,000
   (Being amount received on application and shares allotted)""",
            reviewNote = "Publisher header removed. Journal narration and amounts were visually transcribed from the supplied scan."
        )
    )
}
