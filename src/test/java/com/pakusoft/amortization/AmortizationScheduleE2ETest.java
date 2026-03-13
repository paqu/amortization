package com.pakusoft.amortization;

import com.pakusoft.amortization.bootstrap.AmortizationApplication;
import com.pakusoft.amortization.infrastructure.web.dto.AmortizationRowResponse;
import com.pakusoft.amortization.infrastructure.web.dto.AmortizationScheduleResponse;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.*;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(
        classes = AmortizationApplication.class,
        webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT
)
class AmortizationScheduleE2ETest {

    @LocalServerPort
    int port;

    @Autowired
    TestRestTemplate restTemplate;

    private String url() {
        return "http://localhost:" + port + "/api/v1/amortization-schedules";
    }

    @Test
    void shouldReturnCorrectAnnuityScheduleFor100kAt5PercentOver1Year() {
        var requestBody = Map.of(
                "loanPrincipal",      100_000,
                "annualInterestRate", 0.05,
                "loanTermYears",      1,
                "amortizationType",   "ANNUITY"
        );

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        ResponseEntity<AmortizationScheduleResponse> response = restTemplate.exchange(
                url(),
                HttpMethod.POST,
                new HttpEntity<>(requestBody, headers),
                AmortizationScheduleResponse.class
        );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);

        AmortizationScheduleResponse body = response.getBody();
        assertThat(body).isNotNull();
        assertThat(body.rows()).hasSize(12);

        record ExpectedRow(int period, String openingBalance, String payment,
                           String principal, String interest, String endingBalance) {}

        List<ExpectedRow> expected = List.of(
                new ExpectedRow(1,  "100000.00", "8560.75", "8144.08", "416.67", "91855.92"),
                new ExpectedRow(2,  "91855.92",  "8560.75", "8178.02", "382.73", "83677.90"),
                new ExpectedRow(3,  "83677.90",  "8560.75", "8212.09", "348.66", "75465.81"),
                new ExpectedRow(4,  "75465.81",  "8560.75", "8246.31", "314.44", "67219.51"),
                new ExpectedRow(5,  "67219.51",  "8560.75", "8280.67", "280.08", "58938.84"),
                new ExpectedRow(6,  "58938.84",  "8560.75", "8315.17", "245.58", "50623.67"),
                new ExpectedRow(7,  "50623.67",  "8560.75", "8349.82", "210.93", "42273.85"),
                new ExpectedRow(8,  "42273.85",  "8560.75", "8384.61", "176.14", "33889.25"),
                new ExpectedRow(9,  "33889.25",  "8560.75", "8419.54", "141.21", "25469.70"),
                new ExpectedRow(10, "25469.70",  "8560.75", "8454.62", "106.12", "17015.08"),
                new ExpectedRow(11, "17015.08",  "8560.75", "8489.85",  "70.90",  "8525.23"),
                new ExpectedRow(12, "8525.23",   "8560.75", "8525.23",  "35.52",     "0.00")
        );

        for (int i = 0; i < 12; i++) {
            AmortizationRowResponse row = body.rows().get(i);
            ExpectedRow exp = expected.get(i);

            assertThat(row.period())
                    .as("period wiersza %d", i + 1)
                    .isEqualTo(exp.period());

            assertBD(row.openingBalance(),   exp.openingBalance());
            assertBD(row.payment(),          exp.payment());
            assertBD(row.principalPayment(), exp.principal());
            assertBD(row.interestPayment(),  exp.interest());
            assertBD(row.endingBalance(),    exp.endingBalance());
        }
    }

    private void assertBD(BigDecimal actual, String expected) {
        assertThat(actual.setScale(2, RoundingMode.HALF_UP))
                .as("expected: %s, actual: %s", expected, actual)
                .isEqualByComparingTo(new BigDecimal(expected));
    }
}
